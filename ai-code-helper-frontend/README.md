## AI 编程小助手（前端）

一个基于 Vue3 + Vite 的单页聊天室应用，用于对接后端 AI 编程小助手服务，通过 SSE 流式展示 AI 回复。

### 启动步骤

1. 安装依赖

```bash
cd ai-code-helper-frontend
npm install
```

2. 启动本地开发服务器

```bash
npm run dev
```

默认会在 `http://localhost:5173` 运行。

### 与后端联调

- Vite 已在 `vite.config.js` 中配置代理，将以 `/api` 开头的请求代理到 `http://localhost:8081`。
- 本应用通过浏览器 `EventSource` 直接访问：

  - `GET /api/ai/chat?memoryId=<会话ID>&message=<问题>`
  - 该接口返回 `text/event-stream` SSE 流，每一段内容会实时拼接为 AI 的回复。

请确认后端 SpringBoot 服务已在 `http://localhost:8081` 启动。


