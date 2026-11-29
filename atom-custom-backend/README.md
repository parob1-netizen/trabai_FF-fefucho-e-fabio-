# Atom Customs — Back-end (Java + Spring Boot + Banco Relacional)

API REST desenvolvida em **Java 17** com **Spring Boot 3** e **Spring Data JPA** conectada a banco de dados relacional (**PostgreSQL** por padrão, com suporte pronto para **MySQL**).

## Modelagem do Banco de Dados (Tabelas criadas automaticamente pelo Hibernate)
- **`usuarios`**: `id`, `nome`, `email` (único), `senha`, `criado_em`.
- **`pecas_custom`**: `id`, `title`, `category` (`TIRES`, `HANDLEBARS`, `FAIRINGS`), `image`, `alt`, `description`, `selo_conformidade_verde`.
- **`curtidas`**: `id`, `usuario_id` (FK), `peca_id` (FK), `curtido_em` — tabela associativa N:N entre usuários e peças curtidas.

## Como conectar ao Banco de Dados

### Opção A: Usando Docker (mais rápido)
Na pasta `atom-custom-backend`, execute:
```bash
docker-compose up -d
```
Isso sobe o PostgreSQL na porta `5432` com o banco `atomcustom` (`postgres` / `password`).

### Opção B: PostgreSQL ou MySQL instalado no PC (pgAdmin / DBeaver / XAMPP)
1. **PostgreSQL:** Crie um banco chamado `atomcustom` e ajuste `spring.datasource.username` e `spring.datasource.password` em `src/main/resources/application.properties`.
2. **MySQL:** Abra `src/main/resources/application.properties`, comente as linhas do PostgreSQL e descomente o bloco do MySQL.

## Como rodar a API
```bash
mvn spring-boot:run
```
Na primeira execução, o `DataInitializer` cria as tabelas e insere os 2 usuários iniciais e as 10 peças do catálogo automaticamente.

## Endpoints da API
- `GET /api/pecas` — Lista todas as peças do banco.
- `GET /api/pecas?categoria=TIRES` — Filtra por categoria (`TIRES`, `HANDLEBARS`, `FAIRINGS`).
- `GET /api/pecas/{id}/checklist-legal` — Gera o checklist DETRAN/INMETRO conforme o Selo de Conformidade.
- `POST /api/pecas` — Cadastra uma nova peça no banco.
- `PUT /api/pecas/{id}` — Atualiza uma peça existente.
- `DELETE /api/pecas/{id}` — Remove uma peça do banco.
- `POST /api/pecas/{id}/curtir?usuarioId=1` — Salva ou remove a curtida do usuário na tabela `curtidas`.
- `GET /api/pecas/favoritos/{usuarioId}` — Lista as peças curtidas por um usuário.
- `POST /api/auth/login` — Autentica usuário no banco (`fefucho@atomcustom.com.br` / `123456`).
- `POST /api/auth/registrar` — Grava novo usuário na tabela `usuarios`.
