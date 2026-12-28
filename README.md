# spring-ai

Spring AI examples. Each folder is a standalone Spring Boot (Maven) project.

| Folder | What it shows |
|---|---|
| [01-chat-client](01-chat-client) | A REST API that sends a message to OpenAI with `ChatClient` |

## Run

Set your OpenAI API key as an environment variable. Never commit a real key.

```bash
export OPEN_API_KEY="your-key"
cd 01-chat-client
./mvnw spring-boot:run
```

Then open `http://localhost:8080/ai/chat?message=Hi`.

## Author

Mohammad Mateen ([@mateenms](https://github.com/mateenms))
