# GeminiExample (AIAgentExample)

A minimal Spring Boot demo that generates images with **Google Gemini** through **LangChain4j** and serves them over a REST endpoint.

## Tech Stack

- Java 17
- Spring Boot 3.5.0 (`spring-boot-starter-web`)
- LangChain4j 1.15.0 (`langchain4j`, `langchain4j-core`, `langchain4j-google-ai-gemini`, `langchain4j-spring-boot-starter` 1.15.0-beta25)
- Maven (wrapper included)

## Project Structure

```
src/main/java/net/irfan/langchain4j/
├── GenAiApplication.java   # Spring Boot entry point
├── GeminiConfig.java       # GoogleAiGeminiImageModel bean configuration
└── ImageController.java    # REST endpoint for image generation
src/main/resources/
└── application.properties  # App config (port, API key)
```

## Configuration

`src/main/resources/application.properties`:

```properties
spring.application.name=irfan-gemini-gen-ai
gemini.api.key=${GEMINI-API-KEY}
server.port=8888
```

Set your Google AI Studio API key as an environment variable before starting:

```bash
# Windows (PowerShell)
$env:GEMINI-API-KEY = "your-api-key"

# Linux / macOS
export GEMINI-API-KEY=your-api-key
```

The image model is configured in `GeminiConfig.java`:

- Model: `gemini-3-pro-image-preview`
- Aspect ratio: `16:9`
- Image size: `8K`

## Running the Application

```bash
./mvnw spring-boot:run
```

Or on Windows:

```cmd
mvnw.cmd spring-boot:run
```

The app starts on **http://localhost:8888**.

## API

### `GET /api/gen/image`

Generates an image from a text prompt and returns it as a downloadable PNG.

| Param     | Type   | Required | Default                                                |
|-----------|--------|----------|--------------------------------------------------------|
| `prompt`  | String | No       | `A cinematic shot of a futuristic city at sunset`      |

Example:

```bash
curl -L "http://localhost:8888/api/gen/image?prompt=a%20cat%20astronaut" -o output.png
```

Response: binary image data (`application/octet-stream`) with a `Content-Disposition` attachment header.

## How It Works

1. `GeminiConfig` builds a `GoogleAiGeminiImageModel` bean using the API key from properties.
2. `ImageController` injects the model and, on request, calls `imageModel.generate(prompt)`.
3. The returned `Image` carries base64 data, which is decoded to bytes and returned in the HTTP response.

## Notes

- The `Content-Disposition` filename is currently a hardcoded absolute path (`D:\output.png`); adjust it if you need a proper download filename.
- Only a default context-load test exists (`Langchain4jApplicationTests`).
