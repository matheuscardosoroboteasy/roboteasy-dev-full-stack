<script setup>
import { onMounted, ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import { useChatStore } from '@/stores/chat.store';
import { useAuthStore } from '@/stores/auth.store';

const router = useRouter();
const chatStore = useChatStore();
const authStore = useAuthStore();

const searchQuery = ref('');

onMounted(async () => {
    if (!authStore.isAuthenticated) {
        router.push('/login');
        return;
    }
    if (!chatStore.isConnected) {
        chatStore.connect();
    }
    await chatStore.fetchOnlineUsers();
});

const availableUsers = computed(() => {
    const currentUser = authStore.user?.username;
    if (!chatStore.onlineUsers) return [];
    
    if (currentUser) {
        return chatStore.onlineUsers.filter(user => user.username !== currentUser);
    }
    return chatStore.onlineUsers;
});

const filteredUsers = computed(() => {
    if (!searchQuery.value) return availableUsers.value;
    
    return availableUsers.value.filter(user => 
        user.username.toLowerCase().includes(searchQuery.value.toLowerCase())
    );
});

const currentUsername = computed(() => authStore.user?.username || 'Usuário');
const isConnected = computed(() => chatStore.isConnected);

const reloadUsers = async () => {
    await chatStore.fetchOnlineUsers();
};

const startChat = (user) => {
    chatStore.selectUser(user.id);
    router.push(`/chat/${user.id}`);
};

const logout = () => {
    authStore.logout();
    chatStore.disconnect();
    router.push('/login');
};
</script>

<template>
  <div class="page-container">
    <div class="modal-card">
      
      <div class="modal-top">
        <div class="current-user">
            <div class="my-avatar">
                <img :src="`https://ui-avatars.com/api/?name=${currentUsername}&background=random`" alt="Avatar">
                <span class="status-dot-large" :class="{ online: isConnected }"></span>
            </div>
            <div class="my-info">
                <h3>{{ currentUsername }}</h3>
                <span class="my-status" :class="{ online: isConnected }">
                    {{ isConnected ? 'Online' : 'Offline' }}
                </span>
            </div>
        </div>

        <div class="search-box">
          <span class="search-icon">🔍</span>
          <input 
            v-model="searchQuery" 
            type="text" 
            placeholder="Pesquisar"
          />
        </div>
      </div>

      <div class="divider"></div>

      <div class="list-header">
        <div class="title-section">
          <h2>Usuários Online</h2>
          <span class="user-count">{{ availableUsers.length }} online agora</span>
        </div>
        
        <button @click="reloadUsers" class="btn-reload">
          <span class="status-dot" :class="{ online: true }"></span>
          Recarregar ⟳
        </button>
      </div>

      <div class="user-list">
        <div v-if="filteredUsers.length === 0" class="empty-state">
          Nenhum usuário online no momento.
        </div>
        
        <div 
          v-for="user in filteredUsers" 
          :key="user.id" 
          class="user-item"
          @click="startChat(user)"
        >
          <div class="user-avatar">
            <img :src="`https://ui-avatars.com/api/?name=${user.username}&background=random`" alt="Avatar">
            <span class="avatar-status online" v-if="user.online"></span>
          </div>
          <div class="user-details">
            <div class="user-name">
                <h3>{{ user.username }}</h3>
                <span class="status-text">Online agora</span>
            </div>
          </div>
          <div class="list-status-indicator online"></div>
        </div>
      </div>
    
        <div class="modal-footer">
            <button @click="logout" class="btn-logout-link">Sair</button>
        </div>
    </div>
  </div>
</template>

<style scoped>
.page-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background-color: var(--color-bg);
  padding: 1rem;
}

.modal-card {
  background: white;
  width: 100%;
  max-width: 480px;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.05);
  display: flex;
  flex-direction: column;
  overflow: hidden; 
  height: 80vh; 
  max-height: 700px;
}

.modal-top {
    padding: 1.5rem;
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 1rem;
    background-color: #fafbfc;
}

.current-user {
    display: flex;
    align-items: center;
    gap: 1rem;
}

.my-avatar {
    position: relative;
    width: 48px;
    height: 48px;
}

.my-avatar img {
    width: 100%;
    height: 100%;
    border-radius: 50%;
    object-fit: cover;
}

.status-dot-large {
    position: absolute;
    bottom: 2px;
    right: 2px;
    width: 12px;
    height: 12px;
    background-color: #9ca3af;
    border: 2px solid white;
    border-radius: 50%;
}
.status-dot-large.online {
    background-color: #22c55e;
}

.my-info {
    display: flex;
    flex-direction: column;
}

.my-info h3 {
    font-size: 1rem;
    font-weight: 700;
    color: #1f2937;
    margin: 0;
}

.my-status {
    font-size: 0.85rem;
    color: #9ca3af;
    display: flex;
    align-items: center;
    gap: 0.25rem;
}

.my-status.online {
    color: #22c55e;
}
.my-status.online::before {
    content: '●';
    font-size: 0.8rem;
}

.search-box {
  position: relative;
  width: 180px;
}

.search-box input {
  width: 100%;
  padding: 0.6rem 0.5rem 0.6rem 2.2rem;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  font-size: 0.9rem;
  outline: none;
  background: #fff;
  transition: border-color 0.2s;
}
.search-box input:focus {
    border-color: #3b82f6;
}

.search-icon {
  position: absolute;
  left: 0.7rem;
  top: 50%;
  transform: translateY(-50%);
  font-size: 0.9rem;
  color: #9ca3af;
}

.divider {
    height: 1px;
    background-color: #f3f4f6;
    margin: 0 1.5rem;
}

/* LIST HEADER */
.list-header {
    padding: 1rem 1.5rem;
    display: flex;
    justify-content: space-between;
    align-items: center;
    background-color: #f9fafb;
}

.title-section h2 {
  font-size: 1.1rem;
  font-weight: 600;
  color: #374151;
  margin: 0;
}

.user-count {
  font-size: 0.85rem;
  color: #6b7280;
}

.btn-reload {
  background: white;
  border: 1px solid #e5e7eb;
  color: #374151;
  font-size: 0.85rem;
  font-weight: 500;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.4rem 0.8rem;
  border-radius: 6px;
  transition: all 0.2s;
}

.btn-reload:hover {
  background: #f3f4f6;
  border-color: #d1d5db;
}

.status-dot {
    width: 8px;
    height: 8px;
    background-color: #22c55e;
    border-radius: 50%;
}

/* LIST */
.user-list {
  flex: 1;
  overflow-y: auto; 
  padding: 0;
}

.user-item {
  display: flex;
  align-items: center;
  padding: 1rem 1.5rem;
  cursor: pointer;
  transition: background 0.2s;
  border-bottom: 1px solid #f9fafb;
}

.user-item:hover {
  background-color: #f8fafc;
}

.user-avatar {
  position: relative;
  margin-right: 1rem;
}

.user-avatar img {
  width: 42px;
  height: 42px;
  border-radius: 50%;
  object-fit: cover;
}

.avatar-status {
  position: absolute;
  bottom: 0px;
  right: 0px;
  width: 10px;
  height: 10px;
  background-color: #22c55e;
  border: 2px solid white;
  border-radius: 50%;
}

.user-details {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.user-name h3 {
  margin: 0;
  font-size: 0.95rem;
  font-weight: 600;
  color: #1f2937;
}

.status-text {
  font-size: 0.8rem;
  color: #9ca3af;
}

.list-status-indicator {
  width: 8px;
  height: 8px;
  background-color: #22c55e;
  border-radius: 50%;
  margin-left: 0.5rem;
}

.modal-footer {
    padding: 1rem;
    text-align: center;
    border-top: 1px solid #f3f4f6;
    margin-top: auto;
}

.btn-logout-link {
    background: none;
    border: none;
    color: #ef4444;
    cursor: pointer;
    font-size: 0.9rem;
    text-decoration: underline;
}

.empty-state {
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100%;
    text-align: center;
    color: #6b7280;
    font-size: 0.95rem;
    padding: 2rem;
}
</style>
