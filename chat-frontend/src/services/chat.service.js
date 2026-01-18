import { Client } from '@stomp/stompjs';
import api from '@/api';

let stompClient = null;

export default {
    connect(token, onMessageReceived) {
        if (!token) return;

        stompClient = new Client({
            brokerURL: `ws://${import.meta.env.VITE_BACKEND_HOST || 'localhost'}:${import.meta.env.VITE_BACKEND_PORT || '8080'}/ws-chat/websocket`,
            connectHeaders: {
                'accept-version': '1.1,1.0',
                'heart-beat': '10000,10000',
                'Authorization': `Bearer ${token}`
            },
            debug: function (str) {
            },
            reconnectDelay: 5000,
            heartbeatIncoming: 10000,
            heartbeatOutgoing: 10000,
        });

        stompClient.onConnect = (frame) => {
            stompClient.subscribe('/user/queue/messages', (message) => {
                if (message.body) {
                    onMessageReceived(JSON.parse(message.body));
                }
            });

        };

        stompClient.onStompError = (frame) => {
        };

        stompClient.activate();
    },

    sendMessage(recipientId, content) {
        if (stompClient && stompClient.connected) {
            const chatMessage = {
                recipientId: recipientId,
                content: content
            };

            stompClient.publish({
                destination: '/app/chat',
                body: JSON.stringify(chatMessage)
            });
        } else {
        }
    },

    disconnect() {
        if (stompClient) {
            stompClient.deactivate();
            stompClient = null;
        }
    },

    async getConversationHistory(user1, user2, page = 0, size = 20) {
        const response = await api.get(`/chat/history?user1=${user1}&user2=${user2}&page=${page}&size=${size}&sort=timestamp,desc`);
        return response.data;
    }
};
