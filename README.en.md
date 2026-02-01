# AI Code Helper

An AI-powered code assistant project supporting intelligent conversation, Retrieval-Augmented Generation (RAG), and MCP protocol extensions.

## Project Overview

AI Code Helper is a Spring Boot application integrating the Qwen large language model to provide intelligent code assistance. The project adopts a modular design and supports extensible AI capabilities.

## Technology Stack

- **Spring Boot** - Application framework  
- **LangChain4j** - AI integration library  
- **Qwen (Tongyi Qianwen)** - Large language model  
- **RAG (Retrieval-Augmented Generation)** - Knowledge retrieval enhancement  
- **MCP (Model Context Protocol)** - Model context protocol  
- **Maven** - Build tool  

## Core Features

### 1. Intelligent Conversation  
Context-aware code assistance via system prompts.

### 2. Retrieval-Augmented Generation (RAG)  
Enhances code suggestions by storing and retrieving knowledge through a vector database.

### 3. MCP Tool Integration  
Supports MCP protocol extensions to connect with various external tools and services.

## Project Structure

```
src/main/java/com/yupi/aicodehelper/
├── AiCodeHelperApplication.java     # Application entry point
├── ai/
│   ├── AiCodeHelper.java           # Core AI assistant service
│   ├── AiCodeHelperService.java    # Service interface
│   ├── AiCodeHelperServiceFactory.java  # Service factory
│   ├── mcp/
│   │   └── McpConfig.java          # MCP configuration class
│   └── rag/
│       └── RagConfig.java          # RAG configuration class
```

## Quick Start

### Prerequisites

- JDK 8+
- Maven 3.6+

### Configuration

Configure the following parameters in `src/main/resources/application.yml`:

```yaml
bigmodel:
  api-key: your-api-key
```

### Build and Run

```bash
# Build the project
./mvnw clean package

# Run the application
java -jar target/ai-code-helper.jar
```

## Usage

The project includes test cases. Refer to the following test methods:

1. **Basic Conversation Test** - `AiCodeHelperTest.testAiCodeHelper()`
2. **Conversation with Memory** - `AiCodeHelperServiceFactoryTest.chatWithMemory()`
3. **RAG Question-Answer Test** - `AiCodeHelperServiceFactoryTest.chatWithRag()`
4. **MCP Tool Test** - `AiCodeHelperServiceFactoryTest.chatWithMcp()`

## Configuration Options

### RAG Configuration  
The project automatically configures vector storage and content retrievers; customization is available via the `RagConfig` class.

### MCP Configuration  
Configure MCP tool providers via the `McpConfig` class; a BigModel API Key is required.

## Testing

```bash
# Run all tests
./mvnw test
```

## License

This project complies with relevant open-source licenses.

## Contribution Guide

Issues and pull requests are welcome.