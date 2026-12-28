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

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/ollama")
    public ResponseEntity<String> chat(@RequestParam("message") String message) {
        log.info("Chat request: {}", message);
        try {
            String response = chatClient.prompt(message).call().content();
            log.info("Chat response: {}", response);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            log.error("Ollama call failed", e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Ollama is not available. Check that Ollama is running and llama3.2 is downloaded.");
        }
    }
}
