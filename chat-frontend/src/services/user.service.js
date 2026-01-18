import api from '@/api';

export default {
    async getOnlineUsers() {
        const response = await api.get('/users/online');
        return response.data;
    }
};
