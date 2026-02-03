<template>
  <div class="app-shell">
    <header class="app-header">
      <div class="brand">
        <div class="brand-avatar">
          <div class="brand-avatar-inner">AI</div>
        </div>
        <div>
          <div class="brand-text-main">AI 编程小助手</div>
          <div class="brand-text-sub">学习 · 面试 · 解题，一站式陪练伙伴</div>
        </div>
      </div>
      <div class="session-info">
        会话 ID：
        <span class="session-id">{{ shortSessionId }}</span>
      </div>
    </header>

    <main class="chat-main">
      <section ref="chatListRef" class="chat-list">
        <div v-if="messages.length === 0" class="chat-empty-hint">
          <div class="hint-pill">提示：输入你的编程问题或面试题，让 AI 帮你拆解思路</div>
          <div>例如：“帮我出 5 道 Vue3 面试题并给出参考答案”</div>
        </div>

        <div
          v-for="(msg, idx) in messages"
          :key="idx"
          class="chat-item-row"
          :class="msg.role === 'user' ? 'user' : 'ai'"
        >
          <div class="chat-bubble-wrap" :style="msg.role === 'user' ? 'flex-direction: row-reverse;' : ''">
            <div class="chat-avatar" :class="msg.role === 'user' ? 'user' : 'ai'">
              {{ msg.role === 'user' ? '你' : 'AI' }}
            </div>
            <div>
              <div class="chat-bubble" :class="msg.role === 'user' ? 'user' : 'ai'">
                {{ msg.content }}
              </div>
              <div class="chat-meta">
                {{ msg.role === 'user' ? '用户' : '编程小助手' }}
                · {{ formatTime(msg.createdAt) }}
                <span v-if="idx === messages.length - 1 && isStreaming"> · 正在思考中</span>
              </div>
            </div>
          </div>
        </div>
      </section>

      <footer class="chat-footer">
        <form class="input-shell" @submit.prevent="handleSend">
          <div class="input-area">
            <textarea
              ref="textareaRef"
              v-model="input"
              class="input-textarea"
              rows="1"
              :disabled="isStreaming"
              placeholder="问问我：算法题怎么优化？简历项目怎么写？面试会问哪些 Vue3 问题？"
              @keydown.enter.exact.prevent="handleEnterKey"
            ></textarea>
            <div class="input-hints">
              <span>按 Enter 发送，Shift + Enter 换行</span>
              <span v-if="isStreaming" class="dotting">
                <span></span><span></span><span></span>
              </span>
            </div>
          </div>
          <button class="send-btn" type="submit" :disabled="!input.trim() || isStreaming">
            <span v-if="!isStreaming">发送</span>
            <span v-else>生成中</span>
          </button>
        </form>
      </footer>
    </main>
  </div>
</template>

<script setup>
import { onMounted, onBeforeUnmount, ref, computed, nextTick } from 'vue';
import axios from 'axios';

const sessionId = ref(null);
const messages = ref([]);
const input = ref('');
const isStreaming = ref(false);
const eventSource = ref(null);
const chatListRef = ref(null);
const textareaRef = ref(null);

const shortSessionId = computed(() => {
  if (!sessionId.value) return '';
  return String(sessionId.value).slice(-6);
});

function generateSessionId() {
  // 使用纯数字，方便后端 Spring Boot 以 int 接收
  return Math.floor(Math.random() * 1_000_000_000);
}

function autoResizeTextarea() {
  if (!textareaRef.value) return;
  const el = textareaRef.value;
  el.style.height = 'auto';
  el.style.height = `${Math.min(el.scrollHeight, 120)}px`;
}

function scrollToBottom() {
  nextTick(() => {
    if (!chatListRef.value) return;
    const el = chatListRef.value;
    el.scrollTop = el.scrollHeight;
  });
}

function formatTime(date) {
  const d = typeof date === 'string' ? new Date(date) : date;
  return d.toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' });
}

function appendUserMessage(content) {
  messages.value.push({
    role: 'user',
    content,
    createdAt: new Date().toISOString()
  });
}

function appendAiMessageChunk(chunk) {
  if (!messages.value.length || messages.value[messages.value.length - 1].role !== 'ai') {
    messages.value.push({
      role: 'ai',
      content: chunk,
      createdAt: new Date().toISOString()
    });
  } else {
    messages.value[messages.value.length - 1].content += chunk;
  }
}

function closeEventSource() {
  if (eventSource.value) {
    eventSource.value.close();
    eventSource.value = null;
  }
}

function startChatStream(message) {
  closeEventSource();

  const memoryId = sessionId.value;
  const params = new URLSearchParams({
    memoryId,
    message
  });

  const url = `/api/ai/chat?${params.toString()}`;

  isStreaming.value = true;

  const es = new EventSource(url);
  eventSource.value = es;

  es.onmessage = (event) => {
    const data = event.data;
    if (data === '[DONE]') {
      isStreaming.value = false;
      closeEventSource();
      return;
    }
    appendAiMessageChunk(data);
    scrollToBottom();
  };

  es.onerror = () => {
    isStreaming.value = false;
    closeEventSource();
  };
}

function handleSend() {
  const content = input.value.trim();
  if (!content || isStreaming.value) return;

  appendUserMessage(content);
  input.value = '';
  autoResizeTextarea();
  scrollToBottom();

  startChatStream(content);
}

function handleEnterKey(e) {
  if (e.shiftKey) {
    input.value += '\n';
    nextTick(autoResizeTextarea);
    return;
  }
  handleSend();
}

onMounted(() => {
  sessionId.value = generateSessionId();
  nextTick(() => {
    autoResizeTextarea();
    textareaRef.value?.focus();
  });
});

onBeforeUnmount(() => {
  closeEventSource();
});
</script>


