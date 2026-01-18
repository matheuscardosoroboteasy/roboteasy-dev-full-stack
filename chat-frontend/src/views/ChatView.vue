<script setup>
import { ref, onMounted, onUnmounted, nextTick, watch, computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useChatStore } from '@/stores/chat.store';
import { useAuthStore } from '@/stores/auth.store';
import ChatBubble from '@/components/ChatBubble.vue';

const route = useRoute();
const router = useRouter();
const chatStore = useChatStore();
const authStore = useAuthStore();

const recipientId = parseInt(route.params.userId);
const recipientName = computed(() => {
    if (chatStore.onlineUsers) {
        const user = chatStore.onlineUsers.find(u => u.id === recipientId);
        if (user) return user.username;
    }
    return 'Usuário'; 
});

const messageInput = ref('');
const messagesEndRef = ref(null);
const messagesAreaRef = ref(null);

const messages = computed(() => chatStore.activeChatMessages);
const isLoadingMore = computed(() => chatStore.isLoadingHistory);

const scrollToBottom = () => {
  nextTick(() => {
    if (messagesEndRef.value) {
      messagesEndRef.value.scrollIntoView({ behavior: 'smooth' });
    }
  });
};

const handleScroll = async () => {
    const element = messagesAreaRef.value;
    if (!element) return;

    if (element.scrollTop === 0 && chatStore.hasMoreMessages && !chatStore.isLoadingHistory) {
        const oldScrollHeight = element.scrollHeight;
        
        await chatStore.loadMoreMessages();
        
        nextTick(() => {
            const newScrollHeight = element.scrollHeight;
            element.scrollTop = newScrollHeight - oldScrollHeight;
        });
    }
};

watch(messages, (newVal, oldVal) => {
    if (chatStore.currentPage === 0 && (!oldVal || oldVal.length === 0)) {
         scrollToBottom();
    } else if (newVal.length === oldVal.length + 1) {
        scrollToBottom();
    }
}, { deep: true });

onMounted(async () => {
  if (!chatStore.isConnected) {
      const token = authStore.user?.token;
      if (token && !chatStore.isConnected) {
          chatStore.connect();
          await chatStore.fetchOnlineUsers();
      }
  }
  
  await chatStore.selectUser(recipientId);
  if (messages.value.length > 0) scrollToBottom();
});

onUnmounted(() => {

});

const sendMessage = () => {
  if (!messageInput.value.trim()) return;
  
  chatStore.sendMessage(messageInput.value);
  messageInput.value = '';
};

const goBack = () => {
  router.push('/users');
};
</script>

<template>
  <div class="chat-view">
    <header class="chat-header">
      <button @click="goBack" class="btn-back">
        ←
      </button>
      
      <div class="header-profile">
          <div class="avatar-container">
            <img :src="`https://ui-avatars.com/api/?name=${recipientName}&background=random`" alt="Avatar">
            <span class="status-dot online"></span>
          </div>
          <div class="header-info">
            <h3>{{ recipientName }}</h3>
            <span class="status">
                <span class="status-indicator"></span>
                Online
            </span>
          </div>
      </div>
    </header>

    <div 
      class="messages-area" 
      ref="messagesAreaRef" 
      @scroll="handleScroll"
    >
      <div v-if="isLoadingMore" class="loading-more">
        <span class="spinner"></span> Carregando mais mensagens...
      </div>

      <div v-for="msg in messages" :key="msg.timestamp" class="message-wrapper">
        <ChatBubble 
          :message="msg" 
          :isMe="msg.sender.id !== recipientId" 
        />
      </div>
      <div ref="messagesEndRef"></div>
    </div>

    <div class="input-area">
      <form @submit.prevent="sendMessage">
        <input 
          v-model="messageInput" 
          placeholder="Digite uma mensagem..." 
          type="text"
        />
        <button type="submit" :disabled="!messageInput.trim()" class="btn-send">
          ➤
        </button>
      </form>
    </div>
  </div>
</template>

<style scoped>
.chat-view {
  display: flex;
  flex-direction: column;
  height: 80vh;
  margin: 2rem auto;
  width: 100%;
  max-width: 600px;
  background: white;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.08);
  overflow: hidden;
}

.chat-header {
  background: white;
  padding: 1rem;
  display: flex;
  align-items: center;
  gap: 1rem;
  border-bottom: 1px solid #f0f0f0;
  z-index: 10;
}

.btn-back {
  background: none;
  border: none;
  font-size: 1.5rem;
  cursor: pointer;
  padding: 0 0.5rem;
  color: #374151;
  transition: opacity 0.2s;
}
.btn-back:hover {
    opacity: 0.7;
}

.header-profile {
    display: flex;
    align-items: center;
    gap: 0.75rem;
}

.avatar-container {
    position: relative;
    width: 40px;
    height: 40px;
}

.avatar-container img {
    width: 100%;
    height: 100%;
    border-radius: 50%;
    object-fit: cover;
}

.status-dot {
    position: absolute;
    bottom: 0;
    right: 0;
    width: 10px;
    height: 10px;
    background-color: #22c55e;
    border: 2px solid white;
    border-radius: 50%;
}

.header-info {
    display: flex;
    flex-direction: column;
}

.header-info h3 {
  font-size: 1rem;
  font-weight: 600;
  margin: 0;
  color: #1f2937;
}

.status {
    font-size: 0.8rem;
    color: #4b5563;
    display: flex;
    align-items: center;
    gap: 0.25rem;
}

.status-indicator {
    width: 6px;
    height: 6px;
    background-color: #22c55e;
    border-radius: 50%;
}


.messages-area {
  flex: 1;
  overflow-y: auto;
  padding: 1rem;
  display: flex;
  flex-direction: column;
  background-color: #f4f6f8; 
  background-image: radial-gradient(#d1d5db 1px, transparent 1px);
  background-size: 20px 20px;
}

.loading-more {
    text-align: center;
    padding: 10px;
    font-size: 0.8rem;
    color: #6b7280;
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 8px;
}

.spinner {
    width: 12px;
    height: 12px;
    border: 2px solid #ccc;
    border-top-color: #22c55e;
    border-radius: 50%;
    animation: spin 1s linear infinite;
}

@keyframes spin {
    to { transform: rotate(360deg); }
}

.input-area {
  background: white;
  padding: 1rem;
  border-top: 1px solid #f0f0f0;
}

form {
  display: flex;
  gap: 0.5rem;
  max-width: 600px;
  margin: 0 auto;
}

input {
  flex: 1;
  border-radius: 20px;
  padding: 0.75rem 1rem;
  border: 1px solid #e5e7eb;
  background: #f9fafb;
  outline: none;
}
input:focus {
    border-color: #d1d5db;
}

.btn-send {
  background: #22c55e;
  color: white;
  width: 42px;
  height: 42px;
  border-radius: 50%;
  border: none;
  font-size: 1.2rem;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: transform 0.1s;
}

.btn-send:active {
  transform: scale(0.95);
}

.btn-send:disabled {
  background: #d1d5db;
  cursor: not-allowed;
}
</style>
