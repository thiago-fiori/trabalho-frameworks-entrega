# Sistema de Gestão de Tarefas - Frameworks Web II

Este projeto é uma aplicação Full Stack desenvolvida como trabalho final da disciplina de Frameworks Web II. O sistema permite o gerenciamento de tarefas (To-Do List) com categorização, permitindo criar, listar, atualizar (marcar como concluída) e excluir tarefas.

## 👥 Integrantes do Grupo
* **Thiago Abreu Fiori** 

## 🔗 Links do Projeto (Deploy)
* **Frontend (Vercel):** (https://trabalho-frameworks-frontend.vercel.app/)
* **Backend (Render):** (https://backend-tarefas-3ol0.onrender.com)
* **Vídeo de Demonstração:** (https://youtu.be/ru4aXK0q9xg)

---

## 🛠️ Tecnologias Utilizadas
* **Backend:** Java 17, Spring Boot 3, Spring Data JPA, MySQL Driver, Lombok.
* **Frontend:** React (Vite), Material UI, Axios, React Router Dom.
* **Banco de Dados:** MySQL (Hospedado no Aiven).
* **Deploy:** Render (Backend) e Vercel (Frontend).

---

## 🚀 Como Executar Localmente

### Pré-requisitos
* Java 17+ instalado.
* Node.js instalado.
* Maven instalado.

### 1. Executando o Backend
1.  Acesse a pasta do backend:
    ```bash
    cd backend
    ```
2.  Configure a variável de ambiente com a senha do banco de dados (Aiven) ou substitua no `application.properties` para testes locais:
    * Variável: `DB_PASSWORD`
3.  Execute o projeto:
    ```bash
    mvn spring-boot:run
    ```
    *O servidor iniciará na porta 8080.*

### 2. Executando o Frontend
1.  Acesse a pasta do frontend:
    ```bash
    cd frontend
    ```
2.  Instale as dependências:
    ```bash
    npm install
    ```
3.  (Opcional) Se estiver rodando o backend localmente, altere o arquivo `src/services/api.js` para `http://localhost:8080`.
4.  Execute o projeto:
    ```bash
    npm run dev
    ```
    *O site abrirá em http://localhost:5173.*