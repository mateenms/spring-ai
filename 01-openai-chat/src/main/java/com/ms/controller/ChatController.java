package com.ms.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Mohammad Mateen
 */
@RestController
@RequestMapping("/ai")
public class ChatController {


    private static final Logger log = LoggerFactory.getLogger(ChatController.class);

    public final  ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClient) {
       this.chatClient =  chatClient.build();
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam("message") String message) {
        log.info("Chat request: {}", message);
        try {
            String response = chatClient.prompt(message).call().content();
            log.info("Chat response: {}", response);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            log.error("OpenAI call failed", e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("OpenAI is not available. Check your API key and internet connection.");
        }
    }
}
