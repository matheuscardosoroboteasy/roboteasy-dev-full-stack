# 🤖 RobotEasy Chat - Full Stack Application

Bem-vindo, esta é uma aplicação de chat em tempo real! Este projeto foi desenvolvido para demonstrar uma arquitetura Full Stack completa.

---

## 📖 Sobre o Projeto

Este é sistema de mensagens instantâneas que permite que usuários se cadastrem, façam login e conversem entre si em tempo real. 

### Principais Funcionalidades
- **Autenticação Segura**: Cadastro e Login de usuários com criptografia e Tokens JWT.
- **Chat em Tempo Real**: Envio e recebimento de mensagens instantâneas usando protocolo STOMP/WebSocket.
- **Status Online**: Visualização de quais usuários estão online no momento.
- **Histórico de Mensagens**: As conversas são salvas no banco de dados e recuperadas ao abrir o chat, em formato de paginação.

---

## 🛠 Tecnologias Utilizadas

### **Backend (Servidor)**
- **Java 17**
- **Spring Boot 3**
- **Spring Security + JWT**
- **Spring WebSocket (STOMP)**
- **PostgreSQL**

### **Frontend (Interface)**
- **Vue.js 3**
- **Vite**
- **Pinia**
- **Axios**
- **SCSS/CSS**

### **Infraestrutura e DevOps**
- **Docker**
- **Docker Compose**
- **Nginx**

---

## 🏗 Estrutura e Arquitetura

O projeto é organizado como um "Monorepo", contendo tanto o frontend quanto o backend no mesmo repositório, facilitando o gerenciamento.

```
roboteasy-dev-full-stack/
├── chat-backend/           # Código fonte do Servidor (API)
│   ├── src/main/java...    # Código Java (Controllers, Services, Models)
│   └── Dockerfile          # Instruções para criar a imagem do backend
│
├── chat-frontend/          # Código fonte da Interface Web
│   ├── src/                # Componentes Vue, Stores, Views
│   ├── nginx.conf          # Configuração do servidor web
│   └── Dockerfile          # Instruções para criar a imagem do frontend
│
└── docker-compose.yml      # Arquivo principal que liga tudo
```

---

## 🔒 Observações de Segurança e Configuração

> **Atenção:** As configurações abaixo são **exclusivas para ambiente de desenvolvimento**.

### 🔑 Credenciais Fixas
Para facilitar o teste e execução local, as senhas e secrets foram fixados no `docker-compose.yml`. **Em um ambiente de produção real, NUNCA deixe essas informações hardcoded.**

**Credenciais de Desenvolvimento:**
- **PgAdmin Email:** `admin@example.com`
- **PgAdmin Senha:** `secretpassword`
- **Banco de Dados User:** `chat_db_user`
- **Banco de Dados Pass:** `chat_db_password`
- **JWT Secret:** `super_secret_key_change_this_in_production_12345`

### ⚙️ Configurações do Backend (Spring Boot)
Algumas propriedades no `application.properties` foram ajustadas para facilitar o debug:

```properties
# Cria/atualiza tabelas automaticamente (ótimo para dev, perigoso em prod pois pode alterar dados)
spring.jpa.hibernate.ddl-auto=update

# Mostra o SQL no console (vital para debugarmos se o ORM está fazendo o esperado)
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 🛡️ Para Produção
Se você for implantar este projeto em produção, lembre-se de:
1.  **Alterar todas as senhas** e usar variáveis de ambiente reais.
2.  **Mudar o JWT Secret**: Na configuração da API Java (`api.security.token.secret`), use um valor longo e aleatório.
    ```properties
    api.security.token.secret=${JWT_SECRET:changeme_in_production_please_make_it_very_long}
    ```
3.  **Desativar o DDL Auto**: Mude `spring.jpa.hibernate.ddl-auto` para `validate` ou `none` e use ferramentas de migração como Flyway ou Liquibase.

---


## 🚀 Como Explorar e Executar o Projeto

### 📋 Pré-requisitos
Antes de começar, você precisa ter apenas **uma** ferramenta instalada: **Docker**.

Escolha a instrução para o seu sistema operacional:

#### 🪟 Windows
1.  Baixe e instale o **Docker Desktop**: [Link para Download](https://www.docker.com/products/docker-desktop/)
2.  Siga a instalação padrão ("Next", "Next", "Finish").
3.  **Importante**: Abra o Docker Desktop e aguarde o ícone da baleia parar de se mexer na barra de tarefas (indicando que está rodando).

#### 🍎 Mac (macOS)
1.  Baixe e instale o **Docker Desktop for Mac**: [Link para Download](https://www.docker.com/products/docker-desktop/) (Escolha entre Chip Intel ou Apple dependendo do seu Mac).
2.  Arraste o ícone do Docker para a pasta de Aplicativos.
3.  Abra o aplicativo "Docker" para iniciar o serviço.

#### 🐧 Linux
A instalação varia conforme a distribuição, mas para Ubuntu/Debian, execute no terminal:

```bash
# Atualize os pacotes
sudo apt-get update

# Instale o Docker
sudo apt-get install docker.io docker-compose-plugin

# Inicie o serviço
sudo systemctl start docker
sudo systemctl enable docker

# (Opcional) Permita rodar sem 'sudo'
sudo usermod -aG docker $USER
newgrp docker
```
*Para outras distribuições (Fedora, Arch, etc), consulte a [documentação oficial](https://docs.docker.com/engine/install/).*

### ▶️ Passos para Exploração e Execução

Siga estes passos na ordem:

#### 1. Baixar o Código
Se você tem o Git instalado, abra seu terminal (Prompt de Comando ou Terminal) e rode:
```bash
git clone <URL_DO_REPOSITORIO>
cd roboteasy-dev-full-stack
```
*Caso não tenha Git, apenas baixe o arquivo ZIP do projeto, extraia em uma pasta e abra essa pasta no seu terminal/editor.*

#### 2. Rodar a Aplicação
No terminal, dentro da pasta raiz do projeto (onde está o arquivo `docker-compose.yml`), execute o comando:

```bash
docker compose up --build
```

**O que vai acontecer?**
- O Docker vai baixar as imagens necessárias (PostgreSQL, Java, Node, Nginx).
- Ele vai **construir** o Backend (compilar o código Java).
- Ele vai **construir** o Frontend (transpilar o Vue.js e configurar o Nginx).
- Ele vai **iniciar** todos os serviços interconectados.

*⏳ Tenha paciência! A primeira vez pode levar alguns minutos dependendo da sua internet, pois ele está baixando e instalando tudo para você.*

Você saberá que terminou quando vir logs coloridos e mensagens indicando que as aplicações iniciaram (ex: `Started ChatBackendApplication`).

#### 3. Acessar a Aplicação
Agora que tudo está rodando, abra seu navegador preferido e acesse:

*   🖥️ **Aplicação Principal (Chat)**: [http://localhost:3000](http://localhost:3000)
    *   Crie uma conta e comece a conversar!

BÔNUS:

*   🗄️ **Gerenciador do Banco de Dados (PgAdmin)**: [http://localhost:8181](http://localhost:8181)
    *   Login: `admin@example.com`
    *   Senha: `secretpassword`
    *   Use para inspecionar as tabelas e dados brutos se tiver curiosidade técnica.

---

## 🧪 Testando a Aplicação (Demonstração)

Para ver o chat funcionando em tempo real, recomendamos o seguinte teste:

1.  Abra uma aba do navegador em [http://localhost:3000](http://localhost:3000).
2.  Clique em **"Criar Conta"** e registre o **Usuário A** (ex: `joao`).
3.  Abra uma **janela anônima** ou outro navegador.
4.  Acesse [http://localhost:3000](http://localhost:3000) novamente.
5.  Crie uma conta para o **Usuário B** (ex: `maria`).
6.  Em uma das janelas, você verá o outro usuário na lista de "Online".
7.  Clique no nome do usuário e envie uma mensagem.
8.  Veja a mensagem chegar instantaneamente na outra janela! 🎉

---

## 📸 Demonstração Visual

### Tela de Login
<img width="451" height="481" alt="image" src="https://github.com/user-attachments/assets/9cb16909-b7d3-4f8a-8672-64602589c348" />

### Tela de Cadastro de Usuários
<img width="432" height="498" alt="image" src="https://github.com/user-attachments/assets/296cd0d8-d26d-4f11-932b-45ba84e046eb" />

### Tela de Usuários Online
<img width="472" height="641" alt="image" src="https://github.com/user-attachments/assets/f0075bfc-861b-44cd-a21f-f1c65611e72f" />

### Chat aberto entre dois participantes
<img width="1433" height="818" alt="image" src="https://github.com/user-attachments/assets/a786c12c-0ca7-4957-9815-dd1b3b10df77" />


---

## 🛑 Como Parar

Para parar a aplicação e liberar recursos do seu computador, vá no terminal onde o comando está rodando e pressione:
`Ctrl + C`

Para remover os containers criados (limpeza completa):
```bash
docker compose down
```
