<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from '@/stores/auth.store';
import AuthForm from '@/components/AuthForm.vue';

const router = useRouter();
const authStore = useAuthStore();

const error = ref('');
const isLoading = ref(false);

const handleRegister = async ({ username, password }) => {
  if (!username || !password) {
    error.value = 'Preencha todos os campos';
    return;
  }

  if (password.length < 6) {
    error.value = 'A senha deve ter no mínimo 6 caracteres';
    return;
  }
  
  error.value = '';
  isLoading.value = true;
  
  try {
    await authStore.register(username, password);
    router.push('/users');
  } catch (err) {
    error.value = 'Falha no cadastro. Tente outro usuário.';
  } finally {
    isLoading.value = false;
  }
};
</script>

<template>
  <AuthForm
    title="Criar Conta"
    subtitle="Cadastre-se para começar"
    buttonText="Cadastrar"
    :loading="isLoading"
    :error="error"
    footerText="Já tem uma conta?"
    footerLinkText="Entrar"
    footerLinkRoute="/login"
    @submit="handleRegister"
  />
</template>
