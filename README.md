# Calculadora Spring

API REST de uma calculadora simples, protegida por autenticação JWT.

## Tecnologias

- Java 8
- Spring Boot 2.7
- Spring Security + JWT (jjwt)
- Lombok
- JaCoCo (com cobertura > 95%)

## Endpoints

| Método | Rota            | Autenticação | Descrição                              |
|--------|-----------------|--------------|----------------------------------------|
| POST   | `/autenticar`   | Não          | Gera um token JWT                      |
| POST   | `/api/calcular` | Sim (Bearer) | Executa uma operação aritmética        |

### Autenticar

```http
POST /autenticar
Content-Type: application/json

{ "usuario": "user", "senha": "senha" }
```

### Calcular

Operações (`opt`): `0` valida valores, `1` soma, `2` subtração, `3` multiplicação, `4` divisão.

```http
POST /api/calcular
Authorization: Bearer <token>
Content-Type: application/json

{ "valor1": 10, "valor2": 5, "opt": 1 }
```

## Executando

```bash
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8042`.

## Camadas

- `controller` — camada web/REST (recebe e valida a requisição, delega ao service)
- `service` — regras de negócio
- `dto` — objetos de entrada e saída
- `exception` — tratamento centralizado de erros
- `security` — autenticação e autorização JWT
