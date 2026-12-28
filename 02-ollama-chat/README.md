# 02-ollama-chat

A Spring AI REST API that chats with a local Ollama model (`llama3.2`). No API key is needed.

## You need

- Java 17
- [Ollama](https://ollama.com/download)

## One-time setup

Install Ollama, open it, then download the model (about 2 GB):

```bash
ollama pull llama3.2
```

## Run

1. Start Ollama (macOS):

   ```bash
   open -a Ollama
   ```

2. Start the project, from this folder:

   ```bash
   ./mvnw spring-boot:run
   ```

3. Call the API from a browser, Postman or curl:

   ```bash
   curl "http://localhost:8080/ai/ollama?message=Hi"
   ```

## Stop

- Project: press `Ctrl+C` in its terminal.
- Ollama: choose **Quit Ollama** from the menu bar icon.

## Problems

| What you see | What to do |
|---|---|
| `Ollama is not available...` | Open Ollama, and check that `ollama list` shows `llama3.2` |
| `Port 8080 was already in use` | Run `./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081` and use port 8081 in the URL |
