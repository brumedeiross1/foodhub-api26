# FoodHub API

Backend em Spring Boot para o Tech Challenge Fase 01. A aplicacao gerencia usuarios do FoodHub, incluindo cadastro, busca, atualizacao de dados, troca de senha e validacao de login.

## Tecnologias

- Java 21
- Spring Boot
- Spring JDBC
- Bean Validation
- Springdoc OpenAPI/Swagger
- PostgreSQL
- Docker e Docker Compose
- Maven
- BCrypt para hash de senha

## Requisitos Atendidos

- Cadastro de usuarios
- Atualizacao de usuarios
- Exclusao de usuarios
- Troca de senha em endpoint separado
- Atualizacao dos demais dados em endpoint distinto do endpoint de senha
- Registro da data da ultima alteracao
- Busca de usuarios por nome
- Garantia de e-mail unico
- Validacao de login por servico
- Dois tipos de usuario: `CLIENTE` e `DONO_RESTAURANTE`
- Versionamento de API com `/api/v1`
- Respostas de erro padronizadas com `ProblemDetail`
- Documentacao Swagger com exemplos de requisicoes e respostas
- Docker Compose com API e PostgreSQL

## Como Executar com Docker Compose

Na raiz do projeto, execute:

```powershell
docker compose up --build
```

A API ficara disponivel em:

```text
http://localhost:8080
```

Swagger:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

Para parar os containers:

```powershell
docker compose down
```

Para parar e apagar os dados do banco:

```powershell
docker compose down -v
```

## Variaveis de Ambiente no Docker

As principais variaveis usadas pelo servico `api` no `docker-compose.yml` sao:

```text
SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/foodhub
SPRING_DATASOURCE_DRIVER=org.postgresql.Driver
SPRING_DATASOURCE_USERNAME=food
SPRING_DATASOURCE_PASSWORD=1234
SPRING_SQL_INIT_MODE=always
```

As credenciais acima sao apenas para ambiente local de desenvolvimento e avaliacao do projeto. Em ambiente real, use variaveis de ambiente externas ou um arquivo `.env` nao versionado.

## Banco de Dados

O Docker Compose sobe um PostgreSQL com:

```text
database: foodhub
usuario: food
senha: 1234
porta: 5432
```

A tabela principal e `users`, criada pelo arquivo [data.sql](src/main/resources/data.sql).

Campos:

- `id`
- `nome`
- `email`
- `login`
- `senha`
- `endereco`
- `tipo`
- `data_ultima_alteracao`

Observacao: as senhas cadastradas pela API sao armazenadas com hash BCrypt. O usuario inicial do `data.sql` usa senha simples para facilitar testes locais e e aceito por compatibilidade no servico de senha.

## Endpoints

Base URL:

```text
http://localhost:8080/api/v1/users
```

### Criar Usuario

```http
POST /api/v1/users
```

Resposta de sucesso: `200 OK`

Body:

```json
{
  "nome": "Maria Cliente",
  "email": "maria.cliente@mail.com",
  "login": "maria_cliente",
  "senha": "123456",
  "endereco": "Rua Central, 100",
  "tipo": "CLIENTE"
}
```

Tipos permitidos:

```text
CLIENTE
DONO_RESTAURANTE
```

### Buscar Usuarios por Nome

```http
GET /api/v1/users?nome=Bruno
```

Resposta de sucesso: `200 OK`

### Atualizar Dados do Usuario

```http
PUT /api/v1/users/{id}
```

Resposta de sucesso: `204 No Content`

Body:

```json
{
  "nome": "Bruno Atualizado",
  "endereco": "Rua Nova, 123"
}
```

Esse endpoint nao altera senha.

### Trocar Senha

```http
PATCH /api/v1/users/{id}/senha
```

Resposta de sucesso: `204 No Content`

Body:

```json
{
  "senhaAtual": "123456",
  "novaSenha": "1234567"
}
```

Esse endpoint altera somente a senha.

### Validar Login

```http
POST /api/v1/users/login
```

Resposta de sucesso: `200 OK`

Body:

```json
{
  "login": "bms1234",
  "senha": "123456"
}
```

Resposta:

```json
true
```

ou:

```json
false
```

### Excluir Usuario

```http
DELETE /api/v1/users/{id}
```

Resposta de sucesso: `204 No Content`

## Padrao de Erros

A API utiliza `ProblemDetail` para padronizar respostas de erro.

Exemplo de erro de validacao:

```json
{
  "type": "about:blank",
  "title": "Erro de validação",
  "status": 400,
  "detail": "Um ou mais campos estão inválidos",
  "fields": {
    "email": "deve ser um endereço de e-mail bem formado",
    "senha": "tamanho deve ser entre 6 e 2147483647"
  }
}
```

Principais status de erro:

- `400 Bad Request`: dados invalidos na requisicao
- `404 Not Found`: usuario nao encontrado
- `409 Conflict`: regra de negocio violada, como e-mail duplicado ou senha atual invalida

## Collection Postman

A collection esta em:

```text
postman/foodhub-api.postman_collection.json
```

Ela cobre os principais cenarios pedidos:

- Cadastro de usuario valido
- Cadastro invalido por e-mail duplicado
- Cadastro invalido por campos obrigatorios faltando
- Troca de senha com sucesso
- Troca de senha com erro
- Atualizacao de dados com sucesso
- Atualizacao de dados com erro
- Busca por nome
- Validacao de login

Para usar:

1. Abra o Postman.
2. Clique em `Import`.
3. Selecione o arquivo `postman/foodhub-api.postman_collection.json`.
4. Execute as requisicoes com a API rodando em `http://localhost:8080`.

## Execucao Local sem Docker

Tambem e possivel rodar localmente com H2 em memoria:

```powershell
.\mvnw.cmd spring-boot:run
```

Nesse modo, a aplicacao usa as configuracoes padrao do `application.properties`.

## Testes

Para executar os testes:

```powershell
.\mvnw.cmd test
```
