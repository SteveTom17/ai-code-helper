

# AI 代码助手 (Ai Code Helper)

基于 AI 的代码助手项目，支持智能对话、检索增强生成 (RAG) 和 MCP 协议扩展。

## 项目简介

AI 代码助手是一个 Spring Boot 应用，集成了通义千问 (Qwen) 大语言模型，提供智能代码辅助功能。项目采用模块化设计，支持多种 AI 能力扩展。

## 技术栈

- **Spring Boot** - 应用框架
- **LangChain4j** - AI 集成库
- **Qwen (通义千问)** - 大语言模型
- **RAG (检索增强生成)** - 知识检索增强
- **MCP (Model Context Protocol)** - 模型上下文协议
- **Maven** - 构建工具

## 核心功能

### 1. 智能对话
基于系统提示词进行上下文感知的代码辅助对话。

### 2. 检索增强生成 (RAG)
通过向量数据库存储和检索知识，提供更准确的代码建议。

### 3. MCP 工具集成
支持 MCP 协议扩展，可连接多种外部工具和服务。

## 项目结构

```
src/main/java/com/yupi/aicodehelper/
├── AiCodeHelperApplication.java     # 应用入口
├── ai/
│   ├── AiCodeHelper.java           # AI 助手核心服务
│   ├── AiCodeHelperService.java    # 服务接口
│   ├── AiCodeHelperServiceFactory.java  # 服务工厂
│   ├── mcp/
│   │   └── McpConfig.java          # MCP 配置类
│   └── rag/
│       └── RagConfig.java          # RAG 配置类
```

## 快速开始

### 环境要求

- JDK 8+
- Maven 3.6+

### 配置说明

在 `src/main/resources/application.yml` 中配置以下参数：

```yaml
bigmodel:
  api-key: your-api-key
```

### 构建运行

```bash
# 构建项目
./mvnw clean package

# 运行应用
java -jar target/ai-code-helper.jar
```

## 使用方式

项目提供了测试用例，可参考以下测试方法：

1. **基础对话测试** - `AiCodeHelperTest.testAiCodeHelper()`
2. **带记忆的对话** - `AiCodeHelperServiceFactoryTest.chatWithMemory()`
3. **RAG 问答测试** - `AiCodeHelperServiceFactoryTest.chatWithRag()`
4. **MCP 工具测试** - `AiCodeHelperServiceFactoryTest.chatWithMcp()`

## 配置选项

### RAG 配置
项目自动配置向量存储和内容检索器，可通过 `RagConfig` 类进行定制。

### MCP 配置
通过 `McpConfig` 类配置 MCP 工具提供者，需要提供 BigModel API Key。

## 测试

```bash
# 运行所有测试
./mvnw test
```

## 许可证

本项目遵循相关开源协议。

## 贡献指南

欢迎提交 Issue 和 Pull Request。

## 前端部分
效果展示：
![输入图片说明](ai%E7%BC%96%E7%A8%8B%E5%8A%A9%E6%89%8B.png)
vue项目，
安装依赖
```npm install
启动：
```npm run dev