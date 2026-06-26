# Lista de Compras API

API REST para gerenciamento de listas de compras. Desenvolvida em Java com Spring Boot, autenticação JWT e banco de dados PostgreSQL.

## Tecnologias

- Java 21
- Spring Boot 3.4
- Spring Security + JWT
- Spring Data JPA / Hibernate
- PostgreSQL 16
- Docker + Docker Compose

## Funcionalidades

- Cadastro e autenticação de usuários com JWT
- Criação e gerenciamento de listas de compras
- Adição de itens com nome, quantidade e preço
- Marcação de itens como pegos durante a compra
- Cálculo automático do total por lista

## Rodando o projeto

**Pré-requisitos:** Docker e Docker Compose instalados.

Clone o repositório e copie o arquivo de exemplo:

```bash
git clone https://github.com/mirtiloo1/listinha-api.git
cd listinha-api
cp docker-compose.example.yml docker-compose.yml
```

Edite o `docker-compose.yml` com suas variáveis e suba os containers:

```bash
docker compose up --build
```

A API estará disponível em `http://localhost:8080`.

## Variáveis de ambiente

| Variável | Descrição |
|---|---|
| `SPRING_DATASOURCE_URL` | URL de conexão com o PostgreSQL |
| `SPRING_DATASOURCE_USERNAME` | Usuário do banco |
| `SPRING_DATASOURCE_PASSWORD` | Senha do banco |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | Estratégia de criação do schema (`update`) |
| `JWT_SECRET` | Chave secreta para assinatura dos tokens JWT (mín. 32 chars) |

## Endpoints

### Usuários

| Método | Rota | Descrição | Auth |
|---|---|---|---|
| POST | `/usuarios/cadastrar` | Cadastra novo usuário | Não |
| POST | `/usuarios/login` | Retorna token JWT | Não |

### Listas

| Método | Rota | Descrição | Auth |
|---|---|---|---|
| GET | `/listas` | Lista todas as listas do usuário | Sim |
| POST | `/listas` | Cria nova lista | Sim |
| DELETE | `/listas/{id}` | Remove uma lista | Sim |

### Itens

| Método | Rota | Descrição | Auth |
|---|---|---|---|
| GET | `/listas/{listaId}/itens` | Lista itens de uma lista | Sim |
| POST | `/listas/{listaId}/itens` | Adiciona item à lista | Sim |
| PATCH | `/listas/{listaId}/itens/{itemId}/pego` | Marca/desmarca item como pego | Sim |
| DELETE | `/listas/{listaId}/itens/{itemId}` | Remove item da lista | Sim |

## Autenticação

Todas as rotas protegidas exigem o header:

```
Authorization: Bearer <token>
```

O token é obtido no endpoint `/usuarios/login` e expira em 24 horas.

## Estrutura do projeto

```
src/main/java/com/listinha/api/
├── controller/     # Camada de entrada HTTP
├── service/        # Regras de negócio
├── repository/     # Acesso ao banco de dados
├── model/          # Entidades JPA
├── dto/            # Objetos de transferência de dados
└── security/       # Configuração JWT e filtros
```

---

Desenvolvido por [@mirtiloo1](https://github.com/mirtiloo1)
