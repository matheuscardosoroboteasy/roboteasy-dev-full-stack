<script setup>
import { computed } from 'vue';

const props = defineProps({
  message: {
    type: Object,
    required: true
  },
  isMe: {
    type: Boolean,
    default: false
  }
});

const formattedTime = computed(() => {
  if (!props.message.timestamp) return '';
  const date = new Date(props.message.timestamp);
  return date.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
});
</script>

<template>
  <div class="bubble-container" :class="{ 'me': isMe }">
    <div class="bubble">
      <div class="content">{{ message.content }}</div>
      <div class="meta">
        <span class="time">{{ formattedTime }}</span>
        <span v-if="isMe" class="tick">✓</span>
      </div>
    </div>
  </div>
</template>

<style scoped>
.bubble-container {
  display: flex;
  margin-bottom: 0.5rem;
}

.bubble-container.me {
  justify-content: flex-end;
}

.bubble {
  max-width: 70%;
  padding: 0.75rem 1rem;
  border-radius: 12px;
  background: white;
  box-shadow: 0 1px 2px rgba(0,0,0,0.1);
  border-bottom-left-radius: 2px;
}

.bubble-container.me .bubble {
  background: var(--color-primary);
  color: white;
  border-bottom-left-radius: 12px;
  border-bottom-right-radius: 2px;
}

.content {
  word-break: break-word;
}

.meta {
  display: flex;
  justify-content: flex-end;
  gap: 0.25rem;
  font-size: 0.7rem;
  opacity: 0.7;
  margin-top: 0.25rem;
}
</style>
