import { defineStore } from 'pinia';
import { useChatStore } from './chat.store';
import authService from '@/services/auth.service';

export const useAuthStore = defineStore('auth', {
    state: () => ({
        user: authService.getCurrentUser(),
        isAuthenticated: authService.isAuthenticated()
    }),
    actions: {
        async login(username, password) {
            try {
                await authService.login(username, password);
                this.user = authService.getCurrentUser();
                this.isAuthenticated = true;

                const chatStore = useChatStore();
                chatStore.connect();
                await chatStore.fetchOnlineUsers();

                return true;
            } catch (error) {
                throw error;
            }
        },
        async register(username, password) {
            try {
                await authService.register(username, password);
                this.user = authService.getCurrentUser();
                this.isAuthenticated = true;
                return true;
            } catch (error) {
                throw error;
            }
        },
        logout() {
            authService.logout();
            this.user = { username: null, token: null };
            this.isAuthenticated = false;
        }
    }
});
