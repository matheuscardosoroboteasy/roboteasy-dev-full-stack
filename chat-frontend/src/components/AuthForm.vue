<script setup>
import { ref } from 'vue';
import { RouterLink } from 'vue-router';

const props = defineProps({
  title: String,
  subtitle: String,
  buttonText: String,
  loading: Boolean,
  error: String,
  footerText: String,
  footerLinkText: String,
  footerLinkRoute: String
});

const emit = defineEmits(['submit']);

const username = ref('');
const password = ref('');

const onSubmit = () => {
  emit('submit', { username: username.value, password: password.value });
};
</script>

<template>
  <div class="auth-container">
    <div class="card">
      <h1>{{ title }}</h1>
      <p class="subtitle">{{ subtitle }}</p>
      
      <form @submit.prevent="onSubmit">
        <div class="form-group">
          <label>Usuário</label>
          <input type="text" v-model="username" placeholder="Digite seu usuário" required />
        </div>
        
        <div class="form-group">
          <label>Senha</label>
          <input type="password" v-model="password" placeholder="Digite sua senha" required />
        </div>
        
        <div class="error" v-if="error">{{ error }}</div>
        
        <button type="submit" :disabled="loading" class="btn-primary">
          {{ loading ? 'Processando...' : buttonText }}
        </button>
      </form>
      
      <div class="toggle-mode">
        {{ footerText }}
        <RouterLink :to="footerLinkRoute">
          {{ footerLinkText }}
        </RouterLink>
      </div>
    </div>
  </div>
</template>

<style scoped>
.auth-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  padding: 1rem;
  background-color: var(--color-bg);
}

.card {
  background: var(--color-surface);
  padding: 2.5rem;
  border-radius: 20px;
  box-shadow: 0 10px 25px -5px rgba(0, 0, 0, 0.05), 0 8px 10px -6px rgba(0, 0, 0, 0.01);
  width: 100%;
  max-width: 400px;
  border: 1px solid rgba(255,255,255,0.5);
}

h1 {
  font-size: 1.8rem;
  font-weight: 700;
  color: var(--color-text);
  margin-bottom: 0.5rem;
  text-align: center;
  letter-spacing: -0.5px;
}

.subtitle {
  text-align: center;
  color: var(--color-text-muted);
  margin-bottom: 2rem;
  font-size: 0.95rem;
}

.form-group {
  margin-bottom: 1.5rem;
}

label {
  display: block;
  margin-bottom: 0.5rem;
  font-size: 0.9rem;
  font-weight: 500;
  color: var(--color-text);
}

input {
  width: 100%;
  padding: 0.85rem;
  border: 1px solid var(--color-border);
  border-radius: 12px;
  transition: all 0.2s;
  background: #f8fafc;
}

input:focus {
  border-color: var(--color-primary);
  background: #ffffff;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.btn-primary {
  width: 100%;
  padding: 0.9rem;
  background: var(--color-primary);
  color: white;
  border-radius: 12px;
  font-weight: 600;
  margin-top: 1rem;
  transition: all 0.2s;
  box-shadow: 0 4px 6px -1px rgba(59, 130, 246, 0.2);
}

.btn-primary:hover:not(:disabled) {
  background: var(--color-primary-dark);
  transform: translateY(-1px);
  box-shadow: 0 6px 8px -1px rgba(59, 130, 246, 0.3);
}

.btn-primary:active:not(:disabled) {
  transform: translateY(0);
}

.btn-primary:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.error {
  color: #ef4444;
  font-size: 0.9rem;
  text-align: center;
  margin-top: 0.5rem;
  padding: 0.5rem;
  background: #fee2e2;
  border-radius: 8px;
}

.toggle-mode {
  text-align: center;
  margin-top: 1.5rem;
  font-size: 0.9rem;
  color: var(--color-text-muted);
}

.toggle-mode a {
  color: var(--color-primary);
  text-decoration: none;
  font-weight: 600;
  margin-left: 0.25rem;
}
</style>
