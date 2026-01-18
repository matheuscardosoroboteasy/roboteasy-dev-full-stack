<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from '@/stores/auth.store';
import AuthForm from '@/components/AuthForm.vue';

const router = useRouter();
const authStore = useAuthStore();

const error = ref('');
const isLoading = ref(false);

const handleLogin = async ({ username, password }) => {
  if (!username || !password) {
    error.value = 'Preencha todos os campos';
    return;
  }
  
  error.value = '';
  isLoading.value = true;
  
  try {
    await authStore.login(username, password);
    router.push('/users');
  } catch (err) {
    error.value = 'Falha no login. Verifique suas credenciais.';
  } finally {
    isLoading.value = false;
  }
};
</script>

<template>
  <AuthForm
    title="Bem-vindo(a)"
    subtitle="Entre para acessar o chat"
    buttonText="Entrar"
    :loading="isLoading"
    :error="error"
    footerText="Novo por aqui?"
    footerLinkText="Criar Conta"
    footerLinkRoute="/register"
    @submit="handleLogin"
  />
</template>
