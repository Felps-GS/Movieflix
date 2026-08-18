# Movieflix

Uma API REST para gerenciamento de filmes, categorias e plataformas de streaming, desenvolvida com Spring Boot e segurança JWT.

## 📋 Sobre o Projeto

Movieflix é uma aplicação backend robusta que permite o cadastro, consulta, atualização e exclusão de filmes, suas categorias e plataformas de streaming associadas. O sistema implementa autenticação e autorização via JWT (JSON Web Token), garantindo que apenas usuários autenticados possam acessar os recursos protegidos.

## 🏗️ Arquitetura

O projeto segue uma arquitetura em camadas (Layered Architecture) com separação clara de responsabilidades:

```
movieflix/
├── src/main/java/com/movieflix/
│   ├── config/                          # Configurações da aplicação
│   │   ├── ApplicationControllerAdvice.java  # Tratamento global de exceções
│   │   ├── SecurityConfig.java              # Configuração do Spring Security
│   │   └── SwaggerConfig.java               # Configuração da documentação Swagger
│   │
│   ├── controller/                      # Camada de apresentação (REST Controllers)
│   │   ├── AuthController.java              # Endpoints de autenticação (register/login)
│   │   ├── CategoryController.java          # CRUD de categorias
│   │   ├── MovieController.java             # CRUD de filmes e consultas especiais
│   │   └── StreamingController.java         # CRUD de plataformas de streaming
│   │
│   ├── dto/                             # Data Transfer Objects
│   │   ├── mapper/                          # Conversores entre Entity e DTO
│   │   │   ├── CategoryMapper.java
│   │   │   ├── MovieMapper.java
│   │   │   ├── StreamingMapper.java
│   │   │   └── UserMapper.java
│   │   ├── request/                         # DTOs de entrada
│   │   │   ├── CategoryRequest.java
│   │   │   ├── LoginRequest.java
│   │   │   ├── MovieRequest.java
│   │   │   ├── StreamingRequest.java
│   │   │   └── UserRequest.java
│   │   └── response/                        # DTOs de saída
│   │       ├── CategoryResponse.java
│   │       ├── LoginResponse.java
│   │       ├── MovieResponse.java
│   │       ├── StreamingResponse.java
│   │       └── UserResponse.java
│   │
│   ├── entity/                          # Entidades JPA (Modelo de dados)
│   │   ├── Category.java                    # Categorias de filmes
│   │   ├── Movie.java                       # Filmes (relacionamento ManyToMany)
│   │   ├── Streaming.java                   # Plataformas de streaming
│   │   └── User.java                        # Usuários do sistema
│   │
│   ├── exception/                       # Exceções customizadas
│   │   ├── ExistingNameOrEmailException.java
│   │   ├── PasswordWeakException.java
│   │   └── UsernameOrPasswordInvalidException.java
│   │
│   ├── repository/                      # Camada de acesso a dados (Spring Data JPA)
│   │   ├── CategoryRepository.java
│   │   ├── MovieRepository.java
│   │   ├── StreamingRepository.java
│   │   └── UserRepository.java
│   │
│   ├── security/                        # Componentes de segurança
│   │   ├── JWTUserData.java                 # DTO com dados do usuário extraídos do JWT
│   │   ├── SecurityFilter.java              # Filtro para validação do token JWT
│   │   └── TokenService.java                # Serviço de geração e validação de tokens
│   │
│   ├── service/                         # Camada de lógica de negócio
│   │   ├── AuthService.java
│   │   ├── CategoryService.java
│   │   ├── MovieService.java
│   │   ├── StreamingService.java
│   │   └── UserService.java
│   │
│   └── MovieflixApplication.java        # Classe principal Spring Boot
│
└── src/main/resources/
    ├── application.yaml                 # Configurações da aplicação
    └── db/migration/                    # Scripts de migração Flyway
        ├── V1__create_table_users.sql
        ├── V2__create_table_category.sql
        ├── V3__create_table_streaming.sql
        ├── V4__create_table_movie.sql
        ├── V5__create_table_movie_category.sql
        └── V6__create_table_movie_streaming.sql
```

## 🚀 Funcionalidades

### Autenticação e Autorização

- **Registro de usuários** com validação de dados
- **Login** com geração de token JWT
- **Proteção de rotas** - apenas usuários autenticados acessam recursos

### Gerenciamento de Categorias

- Criar nova categoria
- Listar todas as categorias
- Buscar categoria por ID
- Atualizar categoria existente
- Excluir categoria

### Gerenciamento de Plataformas de Streaming

- Criar nova plataforma (Netflix, Prime Video, Disney+, etc.)
- Listar todas as plataformas
- Buscar plataforma por ID
- Atualizar plataforma existente
- Excluir plataforma

### Gerenciamento de Filmes

- Criar novo filme com múltiplas categorias e plataformas
- Listar todos os filmes
- Buscar filme por ID
- Buscar filmes por categoria
- Buscar filmes por plataforma de streaming
- Atualizar informações do filme
- Excluir filme

## 📡 Endpoints da API

### Autenticação (`/movieflix/auth`)

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| POST | `/movieflix/auth/register` | Registra um novo usuário | ❌ Pública |
| POST | `/movieflix/auth/login` | Autentica usuário e retorna token JWT | ❌ Pública |

**Exemplo de Registro:**
```json
POST /movieflix/auth/register
{
  "name": "Felipe Gonçalves",
  "email": "felipe@example.com",
  "password": "SenhaSegura123!"
}
```

**Exemplo de Login:**
```json
POST /movieflix/auth/login
{
  "email": "felipe@example.com",
  "password": "SenhaSegura123!"
}

Response:
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Categorias (`/movieflix/category`)

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| POST | `/movieflix/category` | Cria uma nova categoria | ✅ Requerida |
| GET | `/movieflix/category` | Lista todas as categorias | ✅ Requerida |
| GET | `/movieflix/category/{id}` | Busca categoria por ID | ✅ Requerida |
| PUT | `/movieflix/category/{id}` | Atualiza uma categoria | ✅ Requerida |
| DELETE | `/movieflix/category/{id}` | Exclui uma categoria | ✅ Requerida |

**Exemplo:**
```json
POST /movieflix/category
Headers: Authorization: Bearer {token}
{
  "name": "Ação"
}
```

### Plataformas de Streaming (`/movieflix/streaming`)

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| POST | `/movieflix/streaming` | Cria uma nova plataforma | ✅ Requerida |
| GET | `/movieflix/streaming` | Lista todas as plataformas | ✅ Requerida |
| GET | `/movieflix/streaming/{id}` | Busca plataforma por ID | ✅ Requerida |
| PUT | `/movieflix/streaming/{id}` | Atualiza uma plataforma | ✅ Requerida |
| DELETE | `/movieflix/streaming/{id}` | Exclui uma plataforma | ✅ Requerida |

**Exemplo:**
```json
POST /movieflix/streaming
Headers: Authorization: Bearer {token}
{
  "name": "Netflix"
}
```

### Filmes (`/movieflix/movie`)

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| POST | `/movieflix/movie` | Cria um novo filme | ✅ Requerida |
| GET | `/movieflix/movie` | Lista todos os filmes | ✅ Requerida |
| GET | `/movieflix/movie/{id}` | Busca filme por ID | ✅ Requerida |
| GET | `/movieflix/movie/categories/{id}` | Busca filmes por categoria | ✅ Requerida |
| GET | `/movieflix/movie/streamings/{id}` | Busca filmes por plataforma | ✅ Requerida |
| PUT | `/movieflix/movie/{id}` | Atualiza um filme | ✅ Requerida |
| DELETE | `/movieflix/movie/{id}` | Exclui um filme | ✅ Requerida |

**Exemplo de Criação:**
```json
POST /movieflix/movie
Headers: Authorization: Bearer {token}
{
  "title": "Matrix",
  "description": "Um hacker descobre a verdade sobre sua realidade",
  "releaseDate": "1999-03-31",
  "rating": 8.7,
  "categories": [1, 2],
  "streamings": [1]
}
```

## 🔐 Segurança com JWT

O projeto implementa autenticação stateless usando **JSON Web Tokens (JWT)**:

### Como Funciona

1. **Registro/Login**: O usuário se registra ou faz login com email e senha
2. **Geração do Token**: Após autenticação bem-sucedida, um token JWT é gerado contendo:
   - `id`: ID do usuário
   - `name`: Nome do usuário
   - `email`: Email do usuário (subject)
   - `exp`: Data de expiração (24 horas)
   - `iat`: Data de emissão
   - `iss`: Emissor ("movieflix")

3. **Uso do Token**: O cliente inclui o token no header de todas as requisições protegidas:
   ```
   Authorization: Bearer {token}
   ```

4. **Validação**: O `SecurityFilter` intercepta cada requisição e valida o token antes de permitir acesso

### Componentes de Segurança

- **TokenService** (`security/TokenService.java`): Gera e valida tokens JWT usando algoritmo HMAC256
- **SecurityFilter** (`security/SecurityFilter.java`): Filtro que intercepta requisições e valida o token JWT
- **SecurityConfig** (`config/SecurityConfig.java`): Configura o Spring Security com:
  - Desabilitação de CSRF (API REST stateless)
  - Sessões stateless (sem cookies de sessão)
  - Endpoints públicos: `/movieflix/auth/register`, `/movieflix/auth/login`, `/swagger/**`
  - Endpoints protegidos: Todos os demais requerem autenticação
  - Encoder BCrypt para hash de senhas

### Segurança Adicional

- **Senhas criptografadas**: Todas as senhas são armazenadas com hash BCrypt
- **Validação de dados**: Bean Validation nas requisições com `@Valid`
- **Tratamento de exceções**: Handler global para respostas consistentes de erro

## 🗄️ Flyway 

O projeto utiliza **Flyway** para gerenciar as migrações do banco de dados de forma versionada e automatizada.

### Estrutura das Migrações

Os scripts SQL estão em `src/main/resources/db/migration/`:

1. **V1__create_table_users.sql** - Cria tabela de usuários
2. **V2__create_table_category.sql** - Cria tabela de categorias
3. **V3__create_table_streaming.sql** - Cria tabela de plataformas
4. **V4__create_table_movie.sql** - Cria tabela de filmes
5. **V5__create_table_movie_category.sql** - Relacionamento Many-to-Many (Filmes ↔ Categorias)
6. **V6__create_table_movie_streaming.sql** - Relacionamento Many-to-Many (Filmes ↔ Streamings)

### Convenção de Nomenclatura

```
V{versão}__{descrição}.sql
```

- **V**: Prefixo obrigatório
- **Versão**: Número sequencial (1, 2, 3...)
- **__**: Dois underscores separadores
- **Descrição**: Nome descritivo em snake_case

### Como Funciona

1. Na inicialização da aplicação, o Flyway verifica quais migrações já foram aplicadas
2. Aplica automaticamente as migrações pendentes em ordem
3. Registra cada migração na tabela `flyway_schema_history`
4. Garante que cada script seja executado apenas uma vez

### Configuração

No `application.yaml`:
```yaml
spring:
  flyway:
    enabled: true
```

## 🐳 Docker

O projeto está preparado para containerização com Docker, facilitando o deploy e garantindo consistência entre ambientes.

### Spring Boot Docker Compose Support

O projeto inclui a dependência `spring-boot-docker-compose` que permite integração automática com serviços Docker Compose durante o desenvolvimento:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-docker-compose</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>
```

### Configuração do Banco de Dados

O banco PostgreSQL é configurado via variáveis de ambiente no `application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql//localhost${POSTGRES_PORT}/${POSTGRES_DB}
    username: ${POSTGRES_USER}
    password: ${POSTGRES_PASSWORD}
    driver-class-name: org.postgresql.Driver
```

### Como Usar com Docker

Crie um arquivo `docker-compose.yml` na raiz do projeto:

```yaml
version: '3.8'

services:
  postgres:
    image: postgres:15-alpine
    container_name: movieflix-db
    environment:
      POSTGRES_DB: movieflix
      POSTGRES_USER: movieflix
      POSTGRES_PASSWORD: movieflix123
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
volumes:
  postgres_data:
    driver: local
networks:
  movieflix-network:
    driver: bridge
```

**Executar:**
```bash
docker-compose up -d
```

## 📚 Swagger - Documentação Interativa da API

A API possui documentação interativa gerada automaticamente com **Swagger/OpenAPI 3.0**.

### Acessando a Documentação

Após iniciar a aplicação, acesse:

- **Swagger UI**: http://localhost:8080/swagger/index.html
- **OpenAPI JSON**: http://localhost:8080/api/api-docs

### Recursos do Swagger

- **Interface interativa**: Teste todos os endpoints diretamente pelo navegador
- **Autenticação JWT integrada**: Use o botão "Authorize" para adicionar o token Bearer
- **Schemas de request/response**: Visualize a estrutura dos dados
- **Códigos de status HTTP**: Documentação de todas as respostas possíveis

### Configuração

A documentação é configurada em `SwaggerConfig.java`:

### Como Usar o Swagger

1. Acesse `http://localhost:8080/swagger/index.html`
2. Faça login através do endpoint `/movieflix/auth/login`
3. Copie o token JWT retornado
4. Clique no botão **"Authorize"** no topo da página
5. Cole o token no formato: `Bearer {seu-token-aqui}`
6. Agora você pode testar todos os endpoints protegidos

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 4.0.7**
  - Spring Web MVC
  - Spring Data JPA
  - Spring Security
  - Spring Validation
- **PostgreSQL** - Banco de dados relacional
- **Flyway** - Controle de versão do banco
- **JWT (Auth0)** - Autenticação stateless
- **Lombok** - Redução de boilerplate
- **Swagger/OpenAPI 3.0** - Documentação da API
- **Maven** - Gerenciamento de dependências

## 📦 Como Executar

### Pré-requisitos

- Java 17+
- Maven 3.6+
- PostgreSQL 12+ (ou Docker)

### Passo a Passo

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/Felps-GS/movieflix.git
   cd movieflix
   ```

2. **Configure o banco de dados:**
   
   Crie um banco PostgreSQL chamado `movieflix` ou use Docker:
   ```bash
   docker run --name movieflix-db -e POSTGRES_DB=movieflix \
     -e POSTGRES_USER=movieflix -e POSTGRES_PASSWORD=movieflix123 \
     -p 5432:5432 -d postgres:15-alpine
   ```

3. **Configure as variáveis de ambiente:**
   ```bash
   export POSTGRES_PORT=:5432
   export POSTGRES_DB=movieflix
   export POSTGRES_USER=movieflix
   export POSTGRES_PASSWORD=movieflix123
   ```

4. **Execute a aplicação:**
   ```bash
   mvn spring-boot:run
   ```

5. **Acesse a documentação:**
   
   http://localhost:8080/swagger/index.html

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais.

## 👤 Autor

**Felipe Gonçalves de Souza**
- Email: felipeg.desouza4@gmail.com
- GitHub: [@Felps-GS](https://github.com/Felps-GS)

