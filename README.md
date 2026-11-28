# Empréstimo de Livros

API REST para gerenciamento de uma biblioteca, com funcionalidades de cadastro e consulta de livros, gerenciamento de usuários e controle de empréstimos. Desenvolvida com Java 21 e Spring Boot, utilizando Spring Security e JWT para autenticação e autorização.

## Tecnologias

- Java 21
- Spring Boot 4.1.2
- Spring MVC
- Spring Data JPA
- Hibernate
- Spring Security
- JWT (JJWT 0.12.6)
- PostgreSQL
- Maven
- Bean Validation
- BCrypt

## Funcionalidades

- Cadastro e autenticação de usuários.
- Autenticação stateless com JWT.
- Refresh token com expiração e rotação.
- Senhas armazenadas utilizando BCrypt.
- Controle de acesso por roles (USER e ADMIN).
- Cadastro, consulta, atualização e exclusão de livros.
- Gerenciamento de empréstimos.
- Verificação de autorização do usuário sobre seus empréstimos.
- Paginação de listagens por meio do Spring Data Pageable.

## Arquitetura

O projeto segue uma organização em camadas, separando responsabilidades:

```
src/main/java/com/alves/emprestimolivro
├── config        # Configuração de segurança e filtros
├── controller    # Endpoints REST
├── domain        # Entidades e enums
├── dto
│   ├── request  # DTOs de entrada
│   └── response # DTOs de saída
├── mapper        # Conversão entre entidades e DTOs
├── repository    # Persistência com Spring Data JPA
└── service       # Regras de negócio
```

## Autenticação

A API utiliza JWT Bearer Token. Após autenticar-se, inclua o access token no cabeçalho das requisições protegidas:

```
Authorization: Bearer <access_token>
```

O refresh token é utilizado para renovar os tokens, e o sistema mantém refresh tokens persistidos, com expiração e rotação.

## Endpoints

### Autenticação — `/usuario/auth`

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| POST | `/usuario/auth/register` | Cadastro de usuário | Público |
| POST | `/usuario/auth/login` | Autenticação | Público |
| POST | `/usuario/auth/refresh` | Renovação de tokens | Público |
| DELETE | `/usuario/auth/delete` | Remoção de refresh token | Autenticado* |

### Livros — `/livro`

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| GET | `/livro/find` | Listar livros (paginado) | Público |
| POST | `/livro/create` | Cadastrar livro | ADMIN |
| PUT | `/livro/update/{id}` | Atualizar livro | ADMIN |
| DELETE | `/livro/delete/{id}` | Excluir livro | ADMIN |

### Empréstimos — `/emprestimo`

| Método | Endpoint | Descrição | Acesso |
|---|---|---|---|
| GET | `/emprestimo/find` | Listar empréstimos (paginado) | ADMIN |
| POST | `/emprestimo/create` | Criar empréstimo | Autenticado |
| PUT | `/emprestimo/update/{id}` | Atualizar empréstimo | Autenticado |
| DELETE | `/emprestimo/delete/{id}` | Excluir empréstimo | Autenticado |

`*` A rota de exclusão de refresh token está protegida, mas a implementação atual do controller/service precisa ser revisada quanto ao binding do token no request.

## Exemplos de requisição

### Cadastro

`POST /usuario/auth/register`

```json
{
  "nome": "João",
  "email": "joao@example.com",
  "password": "senhaSegura"
}
```

### Login

`POST /usuario/auth/login`

```json
{
  "email": "joao@example.com",
  "password": "senhaSegura"
}
```

### Cadastro de livro

`POST /livro/create` (requer role ADMIN)

```json
{
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": 12345,
  "estoque": 5
}
```

### Criação de empréstimo

`POST /emprestimo/create` (requer autenticação)

```json
{
  "usuarioId": 1,
  "livroId": 1,
  "emprestadoEm": "2026-11-27T10:00:00",
  "previstoPara": "2026-12-10T10:00:00",
  "devolvidoEm": "2026-12-10T10:00:00",
  "statusEmprestimo": "ATIVO"
}
```

## Paginação

Os endpoints de listagem utilizam `Pageable`. Parâmetros padrão do Spring podem ser enviados na query string:

```
GET /livro/find?page=0&size=10
GET /emprestimo/find?page=0&size=10
```

## Como executar

### Requisitos

- JDK 21
- PostgreSQL
- Maven (ou Maven Wrapper)

### 1. Clone

```bash
git clone https://github.com/JoaoVitorAlves-dev/Emprestimo-Livros.git
cd Emprestimo-Livros
```

### 2. Configure o banco de dados

Crie um banco PostgreSQL e configure as propriedades de conexão, JWT e demais parâmetros no arquivo `src/main/resources/application.properties`. Recomenda-se utilizar variáveis de ambiente e não manter credenciais ou segredos diretamente no repositório.

### 3. Execute

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Windows:

```bat
mvnw.cmd spring-boot:run
```

## Testes

O projeto contém uma configuração inicial de teste de contexto Spring Boot. A cobertura automatizada de controllers, serviços, segurança e persistência ainda pode ser ampliada.

## Objetivo

Projeto desenvolvido para praticar construção de APIs REST com Java e Spring Boot, arquitetura em camadas, persistência relacional, DTOs, validação, autenticação JWT e autorização com Spring Security.

## Autor

João Vitor Alves

[GitHub](https://github.com/JoaoVitorAlves-dev)
