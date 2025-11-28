# Saude Híbrido - API Complete (Java / Spring Boot)

Versão estendida: app completo para testes locais.

## Como rodar (IntelliJ / Maven)
1. Importe o projeto como um projeto Maven.
2. Execute `mvn spring-boot:run` ou rode a classe `br.com.saude.SaudeHibridoApplication`.
3. A aplicação roda na porta `8080`.

## Endpoints REST (JSON)
Autenticação Basic Auth (usuário: `dev`, senha: `devpass`).

### Users
- `GET /api/users` - listar usuários (paginação: ?page=0&size=10)
- `POST /api/users` - criar usuário  
  ```json
  { "name": "Fulano", "email": "fulano@example.com" }
  ```
- `GET /api/users/{id}` - obter usuário
- `PUT /api/users/{id}` - atualizar usuário
- `DELETE /api/users/{id}` - apagar usuário

### Habits
- `POST /api/habits` - criar habit
- `GET /api/habits/{id}` - obter habit
- `GET /api/habits/owner/{ownerId}` - obter habits por dono
- `DELETE /api/habits/{id}` - deletar habit

### Health & H2
- Actuator health: `GET /actuator/health`
- H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:saude`)

## Dados de exemplo
Ao iniciar, o app já popula dois usuários (alice@example.com, bruno@example.com) e alguns hábitos.

## Testes rápidos (curl)
List users:
```
curl -u dev:devpass http://localhost:8080/api/users
```
Create user:
```
curl -u dev:devpass -H "Content-Type: application/json" -d '{"name":"New User","email":"new@example.com"}' http://localhost:8080/api/users
```
