## Arquitetura de Software
O sistema utiliza arquitetura **Cliente-Servidor em 3 Camadas (3-Tier)** conteinerizada via Docker:

```mermaid
flowchart LR
    A[Front-end: React + Vite<br/>Porta 5173] -->|Requisições REST / JSON| B[Back-end: Java 17 + Spring Boot<br/>Porta 8080]
    B -->|Spring Data JPA / JDBC| C[(Banco Relacional: PostgreSQL 16<br/>Porta 5432)]
```
- **Camada de Apresentação (Front-end):** SPA em React + TypeScript servida em container Node/Vite.
- **Camada de Aplicação (Back-end):** API REST em Java 17 + Spring Boot 3 dividida em `Controller`, `Service`, `Repository` e `Model/DTO`.
- **Camada de Dados:** Banco relacional PostgreSQL 16 com tabelas `usuarios`, `pecas_custom` e `curtidas` (relacionamento N:N).
