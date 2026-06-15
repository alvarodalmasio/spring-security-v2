# API REST de Produtos (Estoque) com Spring Boot + Spring Security

Projeto da **Prova Prática: Desenvolvimento de CRUD RESTful com Spring Boot, URIs e Enums**.

Implementa um CRUD completo da entidade **Produto** e aplica a mesma camada de
**Spring Security** do repositório de referência do professor Eliel
(`spring-security-v2`): autenticação, perfis `ADMIN`/`USER`, `SecurityFilterChain`,
`permitAll()`, `hasRole()` e `hasAnyRole()`.

## Tecnologias

- Java 21
- Spring Boot 3.4.1 (Web, Data JPA, Security, Validation)
- Banco de dados em memória H2
- Lombok
- Maven

## Estrutura do projeto

```
src/main/java/com/spring/estoque
├── EstoqueApplication.java          # classe main
├── controllers/
│   ├── ProdutoController.java       # CRUD de /api/produtos
│   └── AuthenticationController.java# /auth/login e /auth/register
├── enums/
│   ├── StatusProduto.java           # DISPONIVEL, ESGOTADO, INATIVO
│   └── UserRole.java                # ADMIN, USER
├── models/
│   ├── Produto.java                 # @Entity Produto
│   ├── User.java                    # @Entity User (implements UserDetails)
│   ├── AuthenticationDTO.java       # record (login, password)
│   └── RegisterDTO.java             # record (login, password, role)
├── repositories/
│   ├── ProdutoRepository.java       # JpaRepository<Produto, Long>
│   └── UserRepository.java          # JpaRepository<User, Long>
├── security/
│   └── SecurityConfiguration.java   # SecurityFilterChain + beans
└── services/
    ├── ProdutoService.java          # regras de negócio do Produto
    └── UserService.java             # UserDetailsService
```

## Entidade Produto

| Campo      | Tipo          | Descrição                              |
|------------|---------------|----------------------------------------|
| id         | Long          | Identificador único (auto-incremento)  |
| nome       | String        | Nome do produto                        |
| descricao  | String        | Descrição detalhada                    |
| preco      | BigDecimal    | Preço unitário                         |
| status     | StatusProduto | DISPONIVEL, ESGOTADO ou INATIVO        |

## Como compilar e executar

```bash
# compilar
./mvnw clean package        # ou: mvn clean package

# executar
./mvnw spring-boot:run      # ou: mvn spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

Console do banco H2: `http://localhost:8080/h2-console`
(JDBC URL: `jdbc:h2:mem:estoque`, user: `sa`, sem senha).

## Segurança / Perfis

As rotas seguem o padrão do repositório de referência:

| Rota                         | Acesso                       |
|------------------------------|------------------------------|
| `POST /auth/register`        | público (`permitAll`)        |
| `POST /auth/login`           | público (`permitAll`)        |
| `GET /api/produtos/**`       | autenticado (`ADMIN`/`USER`) |
| `POST /api/produtos`         | apenas `ADMIN` (`hasRole`)   |
| `PUT /api/produtos/{id}`     | apenas `ADMIN` (`hasRole`)   |
| `DELETE /api/produtos/{id}`  | apenas `ADMIN` (`hasRole`)   |

> A autenticação usa HTTP Basic (usuário/senha) sobre o `AuthenticationManager`.

## Endpoints do CRUD

| Método | URI                  | Descrição              | Status sucesso |
|--------|----------------------|------------------------|----------------|
| POST   | `/api/produtos`      | Criar produto          | 201 Created    |
| GET    | `/api/produtos`      | Listar todos           | 200 OK         |
| GET    | `/api/produtos/{id}` | Buscar por ID          | 200 OK / 404   |
| PUT    | `/api/produtos/{id}` | Atualizar produto      | 200 OK / 404   |
| DELETE | `/api/produtos/{id}` | Deletar produto        | 204 / 404      |

## Exemplos de requisições (curl)

### 1. Registrar um usuário ADMIN
```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"login":"admin","password":"123456","role":"ADMIN"}'
```

### 2. Registrar um usuário comum USER
```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"login":"user","password":"123456","role":"USER"}'
```

### 3. Criar produto (precisa de ADMIN)
```bash
curl -X POST http://localhost:8080/api/produtos \
  -u admin:123456 \
  -H "Content-Type: application/json" \
  -d '{"nome":"Teclado","descricao":"Teclado mecanico","preco":250.00,"status":"DISPONIVEL"}'
```

### 4. Listar produtos (ADMIN ou USER autenticado)
```bash
curl -X GET http://localhost:8080/api/produtos -u user:123456
```

### 5. Buscar produto por ID
```bash
curl -X GET http://localhost:8080/api/produtos/1 -u user:123456
```

### 6. Atualizar produto (precisa de ADMIN)
```bash
curl -X PUT http://localhost:8080/api/produtos/1 \
  -u admin:123456 \
  -H "Content-Type: application/json" \
  -d '{"nome":"Teclado RGB","descricao":"Teclado mecanico RGB","preco":300.00,"status":"ESGOTADO"}'
```

### 7. Deletar produto (precisa de ADMIN)
```bash
curl -X DELETE http://localhost:8080/api/produtos/1 -u admin:123456
```
