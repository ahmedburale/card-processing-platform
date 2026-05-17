# Card Processing Platform

Portfolio project for a **Java Application Development Engineer** role supporting enterprise credit-card processing systems.

This repository demonstrates:

- Java 21, Spring Boot 4, Maven, IntelliJ IDEA Ultimate
- Java microservices with REST APIs
- Spring Security with JWT authentication and role-based authorization
- Spring Data JPA + Hibernate with PostgreSQL
- MongoDB incident/audit document storage
- Redis-backed read cache
- OpenAPI/Swagger documentation
- JUnit, Mockito, Spring MVC tests, Testcontainers integration test structure
- Docker Compose local runtime
- Kubernetes manifests
- GitHub Actions CI
- Production-support patterns: incident triage, root-cause notes, correlation IDs, health checks, metrics

## Architecture

```text
card-processing-platform
├── auth-service   : user registration/login and JWT token issuing
├── card-service   : cards, transactions, authorizations, incident logs
├── docker-compose : PostgreSQL, MongoDB, Redis, services
├── k8s            : deployment/service/config manifests
└── .github        : CI workflow
```

### Services

| Service | Port | Responsibility |
|---|---:|---|
| auth-service | 8081 | Register users, authenticate credentials, issue JWTs |
| card-service | 8082 | Manage card accounts, authorize purchases, expose transaction APIs, record incidents |

## Local prerequisites on macOS Pro M4

Install the following:

```bash
brew install openjdk@21 maven docker git
```

Add Java 21 to your shell:

```bash
echo 'export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"' >> ~/.zshrc
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 21)' >> ~/.zshrc
source ~/.zshrc
java -version
mvn -version
```

Open IntelliJ IDEA Ultimate:

1. `File -> Open`
2. Select this repository root.
3. Choose **Load Maven Project**.
4. Set Project SDK to Java 21.
5. Enable annotation processing only if you add Lombok later; this project intentionally avoids Lombok for clean explicit code.

## Run locally with Docker Compose

```bash
cp .env.example .env
docker compose up --build
```

Swagger/OpenAPI:

- Auth service: <http://localhost:8081/swagger-ui.html>
- Card service: <http://localhost:8082/swagger-ui.html>

Actuator:

- <http://localhost:8081/actuator/health>
- <http://localhost:8082/actuator/health>

## Run from IntelliJ without containers for services

Start backing infrastructure:

```bash
docker compose up -d postgres mongo redis
```

Then run these Spring Boot main classes:

- `dev.portfolio.creditcard.auth.AuthServiceApplication`
- `dev.portfolio.creditcard.card.CardServiceApplication`

## API quick test

Register and login:

```bash
curl -X POST http://localhost:8081/api/v1/auth/register \
  -H 'Content-Type: application/json' \
  -d '{"email":"analyst@example.com","password":"Password123!","fullName":"Credit Analyst"}'

TOKEN=$(curl -s -X POST http://localhost:8081/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"email":"analyst@example.com","password":"Password123!"}' | jq -r .accessToken)
```

Create a card account:

```bash
curl -X POST http://localhost:8082/api/v1/cards \
  -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' \
  -d '{"customerId":"CUST-1001","cardholderName":"Credit Analyst","creditLimit":5000.00}'
```

Authorize a purchase:

```bash
CARD_ID=$(curl -s http://localhost:8082/api/v1/cards \
  -H "Authorization: Bearer $TOKEN" | jq -r '.[0].id')

curl -X POST http://localhost:8082/api/v1/authorizations \
  -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' \
  -d "{\"cardId\":\"$CARD_ID\",\"merchantName\":\"Target Hopkins\",\"amount\":42.75,\"currency\":\"USD\"}"
```

Create an incident note:

```bash
curl -X POST http://localhost:8082/api/v1/incidents \
  -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' \
  -d '{"severity":"P2","summary":"Authorization latency spike","rootCause":"Redis unavailable in local test","resolution":"Fallback to database query path validated"}'
```

## Tests

```bash
mvn clean test
```

Optional full verification:

```bash
mvn clean verify
```

## Production support story to explain in interviews

This project includes an `IncidentLog` document model and an API for incident triage notes. A realistic production issue flow:

1. Customer authorization failures are reported.
2. Support checks `/actuator/health` and Prometheus metrics.
3. Logs are filtered by `X-Correlation-Id`.
4. Incident is recorded with severity, root cause, and resolution.
5. A regression test is added before the fix is merged.

## Security notes

- JWT secret is externalized via environment variable.
- Passwords are hashed with BCrypt.
- Card PAN is not stored. The service generates a masked display number and tokenized surrogate.
- Role-based controls separate `USER`, `SUPPORT`, and `ADMIN`.
- Validation is applied at API boundaries with DTOs.

## GitHub portfolio checklist

After pushing to GitHub:

```bash
git init
git add .
git commit -m "Initial card processing platform portfolio project"
git branch -M main
git remote add origin git@github.com:<your-user>/card-processing-platform.git
git push -u origin main
```

Add screenshots of Swagger, Docker Compose, and passing tests to your README for extra portfolio polish.
