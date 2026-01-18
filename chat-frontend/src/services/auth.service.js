import api from '@/api';

export default {
    async login(username, password) {
        const response = await api.post('/auth/login', { username, password });
        if (response.data.token) {
            localStorage.setItem('token', response.data.token);
            localStorage.setItem('username', response.data.username);
            localStorage.setItem('userId', response.data.userId);
        }
        return response.data;
    },

    async register(username, password) {
        const response = await api.post('/auth/register', { username, password });
        if (response.data.token) {
            localStorage.setItem('token', response.data.token);
            localStorage.setItem('username', response.data.username);
            localStorage.setItem('userId', response.data.userId);
        }
        return response.data;
    },

    logout() {
        localStorage.removeItem('token');
        localStorage.removeItem('username');
        localStorage.removeItem('userId');
    },

    getCurrentUser() {
        return {
            username: localStorage.getItem('username'),
            userId: localStorage.getItem('userId'),
            token: localStorage.getItem('token')
        };
    },

    isAuthenticated() {
        return !!localStorage.getItem('token');
    }
};
