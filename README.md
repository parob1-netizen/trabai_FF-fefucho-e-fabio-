# Atom Customs (`trabai-ff-fefucho-e-fabio-`)

Projeto destinado às matérias de Serviços Web, Programação Móvel, Empreendedorismo Digital e Gestão de Qualidade.

## Estrutura do Repositório
- **`front-end/`**: Aplicação web em React + TypeScript + Vite.
- **`Back-end/`**: API REST em Java 17 + Spring Boot 3 + Spring Data JPA.
- **`docker-compose.yml`**: Orquestração completa do **Banco de Dados (PostgreSQL)**, **Back-end (Java)** e **Front-end (React)**.

## Como subir o projeto inteiro no Docker

1. Abra o **Docker Desktop** e aguarde ele iniciar.
2. Abra o terminal na pasta raiz do projeto (onde está o arquivo `docker-compose.yml`).
3. Execute:
   ```bash
   docker compose up --build -d
   ```
4. Acesse os serviços no navegador:
   - **Front-end:** http://localhost:5173
   - **Back-end (API):** http://localhost:8080/api/pecas
   - **Banco PostgreSQL:** `localhost:5432` (Banco: `atomcustom` | Usuário: `postgres` | Senha: `password`)

Para parar todos os containers:
```bash
docker compose down
```
