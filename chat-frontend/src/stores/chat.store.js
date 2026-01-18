import { defineStore } from 'pinia';
import chatService from '@/services/chat.service';
import userService from '@/services/user.service';
import { useAuthStore } from './auth.store';

export const useChatStore = defineStore('chat', {
    state: () => ({
        messages: [],
        onlineUsers: [],
        selectedUserId: null,
        isConnected: false,
        currentPage: 0,
        totalPages: 0,
        isLoadingHistory: false
    }),
    getters: {
        activeChatMessages: (state) => {
            if (!state.selectedUserId) return [];
            return [...state.messages].sort((a, b) => new Date(a.timestamp || a.createdAt) - new Date(b.timestamp || b.createdAt));
        },
        hasMoreMessages: (state) => {
            return state.currentPage < state.totalPages - 1;
        }
    },
    actions: {
        async fetchOnlineUsers() {
            try {
                this.onlineUsers = await userService.getOnlineUsers();
            } catch (error) {

            }
        },
        connect() {
            const authStore = useAuthStore();
            const token = authStore.user?.token;

            if (token) {
                chatService.connect(token, (message) => {
                    this.addMessage(message);
                });
                this.isConnected = true;
            }
        },
        disconnect() {
            chatService.disconnect();
            this.isConnected = false;
            this.messages = [];
        },
        async selectUser(userId) {
            this.selectedUserId = userId;
            this.messages = [];
            this.currentPage = 0;
            this.totalPages = 0;

            await this.loadMessages(0);
        },
        async loadMoreMessages() {
            if (this.isLoadingHistory || !this.hasMoreMessages) return;
            await this.loadMessages(this.currentPage + 1);
        },
        async loadMessages(page) {
            const authStore = useAuthStore();
            const myId = authStore.user?.userId;
            const targetId = this.selectedUserId;

            if (myId && targetId) {
                this.isLoadingHistory = true;
                try {
                    const data = await chatService.getConversationHistory(myId, targetId, page);
                    if (data && data.content) {
                        if (page === 0) {
                            this.messages = data.content;
                        } else {
                            this.messages.push(...data.content);
                        }

                        this.currentPage = data.number;
                        this.totalPages = data.totalPages;
                    }
                } catch (error) {
                } finally {
                    this.isLoadingHistory = false;
                }
            }
        },
        sendMessage(content) {
            if (this.selectedUserId) {
                chatService.sendMessage(this.selectedUserId, content);
            }
        },
        addMessage(message) {
            this.messages.push(message);
        }
    }
});
