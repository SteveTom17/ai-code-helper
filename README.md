

# AI 代码助手 (Ai Code Helper)

基于 AI 的代码助手项目，支持智能对话、检索增强生成 (RAG) 和 MCP 协议扩展。

## 项目简介

AI 代码助手是一个 Spring Boot 应用，集成了通义千问 (Qwen) 大语言模型，提供智能代码辅助功能。项目采用模块化设计，支持多种 AI 能力扩展，包括智能对话、向量检索和外部工具集成。

## 技术栈

- **Spring Boot** - 应用框架
- **LangChain4j** - AI 集成库
- **Qwen (通义千问)** - 大语言模型
- **RAG (检索增强生成)** - 知识检索增强
- **MCP (Model Context Protocol)** - 模型上下文协议
- **Vue** - 前端界面
- **Maven** - 构建工具

## 核心功能

### 1. 智能对话
基于系统提示词进行上下文感知的代码辅助对话，支持流式响应输出。

### 2. 检索增强生成 (RAG)
通过向量数据库存储和检索知识，提供更准确的代码建议和上下文相关回答。

### 3. MCP 工具集成
支持 MCP 协议扩展，可连接多种外部工具和服务，扩展 AI 能力边界。

### 4. 安全护栏
内置输入安全检查机制，敏感词过滤功能保障对话安全。

## 项目结构

```
src/main/java/com/yupi/aicodehelper/
├── AiCodeHelperApplication.java         # 应用入口
├── ai/
│   ├── AiCodeHelper.java                # AI 助手核心服务
│   ├── AiCodeHelperService.java         # 服务接口（带安全护栏）
│   ├── AiCodeHelperServiceFactory.java  # 服务工厂
│   ├── guardrail/
│   │   └── SafeGuardRail.java           # 安全护栏实现
│   ├── listener/
│   │   └── ChatModelListenerConfig.java # ChatModel 监听器配置
│   ├── mcp/
│   │   └── McpConfig.java               # MCP 配置类
│   ├── model/
│   │   └── QwenChatModelConfig.java     # Qwen 聊天模型配置
│   └── rag/
│       └── RagConfig.java               # RAG 配置类
├── config/
│   └── CorsConfig.java                  # 跨域配置
└── controller/
    └── AiController.java                # REST API 控制器
```

## 快速开始

### 环境要求

- JDK 8+
- Maven 3.6+
- Node.js (前端开发)

### 配置说明

在 `src/main/resources/application.yml` 中配置以下参数：

```yaml
bigmodel:
  api-key: your-api-key

langchain4j:
  community:
    dashscope:
      chat-model:
        model-name: qwen-turbo
        api-key: your-dashscope-api-key
```

### 构建运行

**后端：**

```bash
# 构建项目
./mvnw clean package

# 运行应用
java -jar target/ai-code-helper.jar
```

**前端：**

```bash
# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

## 使用方式

### Web API

项目提供了 RESTful API 接口进行 AI 对话：

```
GET /ai/chat?memoryId={id}&message={内容}
```

参数说明：
- `memoryId`: 会话记忆 ID（可选）
- `message`: 对话内容

响应类型：Server-Sent Events (SSE) 流式输出

### 测试用例

项目提供了完整的测试用例，覆盖各项核心功能：

| 测试方法 | 功能描述 | 文件位置 |
|---------|---------|---------|
| `testAiCodeHelper()` | 基础对话测试 | AiCodeHelperTest.java |
| `chatWithMemory()` | 带记忆的对话 | AiCodeHelperServiceFactoryTest.java |
| `chatWithRag()` | RAG 问答测试 | AiCodeHelperServiceFactoryTest.java |
| `chatWithMcp()` | MCP 工具测试 | AiCodeHelperServiceFactoryTest.java |
| `chatWithGuardRail()` | 安全护栏测试 | AiCodeHelperServiceFactoryTest.java |

运行测试：

```bash
./mvnw test
```

## 配置选项

### RAG 配置

项目通过 `RagConfig` 类自动配置向量存储和内容检索器，支持自定义embedding模型和向量数据库。

### MCP 配置

通过 `McpConfig` 类配置 MCP 工具提供者，支持连接外部 MCP 服务扩展功能。

### Qwen 模型配置

在 `QwenChatModelConfig` 中配置通义千问模型参数，支持多种 Qwen 模型版本。

## 许可证

本项目遵循相关开源协议。

## 贡献指南

欢迎提交 Issue 和 Pull Request 参与项目贡献。

## 效果展示

![输入图片说明](ai%E7%BC%96%E7%A8%8B%E5%8A%A9%E6%89%8B.png)