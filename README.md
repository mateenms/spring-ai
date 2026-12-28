# spring-ai

Spring AI examples. Each folder is a standalone Spring Boot (Maven) project.

| Folder | What it shows |
|---|---|
| [01-openai-chat](01-openai-chat) | A REST API that sends a message to OpenAI with `ChatClient` |
| [02-ollama-chat](02-ollama-chat) | A REST API that chats with a local Ollama model, no API key needed |

## Run

For `01-openai-chat`, set your OpenAI API key as an environment variable. Never commit a real key.

```bash
export OPEN_API_KEY="your-key"
cd 01-openai-chat
./mvnw spring-boot:run
```

Then open `http://localhost:8080/ai/chat?message=Hi`.

## Run 02-ollama-chat

Install [Ollama](https://ollama.com), then:

```bash
ollama pull llama3.2
cd 02-ollama-chat
./mvnw spring-boot:run
```

- `http://localhost:8080/ai/ollama?message=Hi`

## Author

Mohammad Mateen ([@mateenms](https://github.com/mateenms))
