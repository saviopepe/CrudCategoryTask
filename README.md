# CrudEGSYS

API REST para gerenciar **tarefas** organizadas por **categorias** (ex.: Casa, Trabalho, Pessoal, Estudos).

- **Categoria**: `id`, `descricao` — CRUD completo.
- **Tarefa**: `id`, `titulo`, `descricao` (opcional), `categoria`, `dataHora` — CRUD completo.

## Stack

- **Linguagem:** Kotlin 2.2 (JDK 17)
- **Framework:** Spring Boot 4 (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`)
- **ORM:** Hibernate (via Spring Data JPA)
- **Banco:** PostgreSQL
- **Migrations:** Flyway
- **Documentação:** springdoc-openapi (Swagger UI)
- **Validação:** Jakarta Bean Validation com mensagens em PT-BR
- **Variáveis de ambiente:** `springboot4-dotenv` (carrega `.env`)
- **Build:** Gradle (Kotlin DSL) com wrapper

## Arquitetura

Camadas separadas em pacotes:

```
com.egsys.crud
├── controller   # endpoints REST
├── service      # regras de negócio + transações
├── repository   # acesso a dados (Spring Data)
├── dto          # contratos de entrada/saída
├── entity       # mapeamento JPA
├── exception    # ApiError + GlobalExceptionHandler
└── config       # OpenAPI
```

## Requisitos

- **JDK 17** (ex.: Eclipse Temurin)
  - Conferir: `java -version`
- **PostgreSQL 13+** rodando em `localhost:5432`

## Configuração

As variáveis ficam em **`.env`** (modelo em `.env.example`):

```env
DB_URL=jdbc:postgresql://localhost:5432/crud_egsys
DB_USERNAME=postgres
DB_PASSWORD=postgres
```

> Variáveis de ambiente do sistema têm precedência sobre o `.env`.

## Como rodar

### 1. Criar o banco

```powershell
psql -U postgres -c "CREATE DATABASE crud_egsys;"
```

### 2. Configurar o `.env`

```powershell
copy .env.example .env
```

Ajuste a senha do Postgres se necessário.

### 3. Subir a aplicação

```powershell
.\gradlew.bat bootRun
```

Na primeira execução, o Flyway cria as tabelas e popula as categorias iniciais.

A API sobe em **http://localhost:8080**.

- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs
