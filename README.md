# Card Processing Platform

Portfolio project for a **Java Application Development Engineer** role supporting enterprise credit-card processing systems.

This repository demonstrates a production-style Java/Spring Boot microservices platform with authentication, secured card APIs, card authorization workflows, relational persistence, document storage, caching, Docker-based local infrastructure, Kubernetes manifests, and CI/CD structure.

---

## What this project demonstrates

- Java 21
- Spring Boot 4
- Maven multi-module project structure
- Java microservices with REST APIs
- Spring Security with JWT authentication
- Role-based authorization
- Spring Data JPA + Hibernate with PostgreSQL
- MongoDB incident/audit document storage
- Redis-backed caching
- OpenAPI/Swagger documentation
- JUnit, Mockito, Spring MVC tests
- Testcontainers-ready integration test structure
- Docker Compose local runtime
- Kubernetes manifests
- GitHub Actions CI
- Production-support patterns:
  - incident triage
  - root-cause documentation
  - correlation IDs
  - health checks
  - readiness/liveness probes
  - metrics-ready actuator endpoints

---

## Architecture

```text
card-processing-platform
├── auth-service   : user registration/login and JWT token issuing
├── card-service   : cards, transactions, authorizations, incident logs
├── docker-compose : PostgreSQL, MongoDB, Redis, services
├── docker         : database initialization scripts
├── docs           : interview and job-description alignment notes
├── k8s            : Kubernetes deployment/service manifests
├── scripts        : local helper scripts
└── .github        : GitHub Actions CI workflow
```

---

## Services

| Service | Port | Responsibility |
|---|---:|---|
| auth-service | 8081 | Register users, authenticate credentials, issue JWTs |
| card-service | 8082 | Manage card accounts, authorize purchases, expose transaction APIs, record incident notes |

---

## Technology stack

| Area | Tools |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4 |
| Build | Maven |
| Security | Spring Security, JWT, BCrypt |
| Relational database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Document database | MongoDB |
| Cache | Redis |
| API documentation | Springdoc OpenAPI / Swagger UI |
| Testing | JUnit, Mockito, Spring MVC tests |
| DevOps | Docker, Docker Compose, Kubernetes manifests |
| CI/CD | GitHub Actions |
| IDE | IntelliJ IDEA Ultimate |

---

## Local prerequisites on macOS Apple Silicon

Install the required tools:

```bash
brew install openjdk@21 maven docker git jq
```

Add Java 21 to your shell:

```bash
echo 'export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"' >> ~/.zshrc
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 21)' >> ~/.zshrc
source ~/.zshrc
```

Verify your local environment:

```bash
java -version
mvn -version
docker --version
docker compose version
git --version
```

Expected Java version:

```text
Java 21
```

---

## IntelliJ IDEA setup

Open IntelliJ IDEA Ultimate:

1. Select `File -> Open`.
2. Select the repository root.
3. Choose **Load Maven Project**.
4. Set Project SDK to **Java 21**.
5. Set Maven Runner JRE to **Java 21**.
6. Set both Spring Boot run configurations to **Java 21**.

Main classes:

```text
dev.portfolio.creditcard.auth.AuthServiceApplication
dev.portfolio.creditcard.card.CardServiceApplication
```

This project intentionally avoids Lombok to keep the code explicit and easy to review.

---

## Environment setup

Copy the example environment file:

```bash
cp .env.example .env
```

The `.env` file is for local development only and should not be committed.

The repository should track:

```text
.env.example
```

The repository should not track:

```text
.env
```

---

## Run locally with Docker Compose

To run the full stack with Docker Compose:

```bash
docker compose up --build
```

This starts:

- PostgreSQL
- MongoDB
- Redis
- auth-service
- card-service

Swagger/OpenAPI:

- Auth service: <http://localhost:8081/swagger-ui/index.html>
- Card service: <http://localhost:8082/swagger-ui/index.html>

If your browser redirects from `/swagger-ui.html`, that is also valid:

- Auth service: <http://localhost:8081/swagger-ui.html>
- Card service: <http://localhost:8082/swagger-ui.html>

Actuator health endpoints:

- <http://localhost:8081/actuator/health>
- <http://localhost:8082/actuator/health>
- <http://localhost:8081/actuator/health/readiness>
- <http://localhost:8082/actuator/health/readiness>
- <http://localhost:8081/actuator/health/liveness>
- <http://localhost:8082/actuator/health/liveness>

---

## Run from IntelliJ with Docker infrastructure

This is the recommended local development mode.

Start only the backing infrastructure:

```bash
docker compose up -d postgres mongo redis
```

Verify infrastructure containers:

```bash
docker compose ps
```

Verify exposed ports:

```bash
nc -zv localhost 5432
nc -zv localhost 27017
nc -zv localhost 6379
```

Optional PostgreSQL readiness check:

```bash
docker exec -it cards-postgres pg_isready -U cards_user -d cards_db
```

Then run these Spring Boot main classes from IntelliJ:

```text
dev.portfolio.creditcard.auth.AuthServiceApplication
dev.portfolio.creditcard.card.CardServiceApplication
```

Verify both services:

```bash
curl http://localhost:8081/actuator/health/readiness
curl http://localhost:8082/actuator/health/readiness
curl http://localhost:8081/actuator/health/liveness
curl http://localhost:8082/actuator/health/liveness
```

Expected response:

```json
{"status":"UP"}
```

---

## Frontend support console

The card service includes a small static support console:

```text
http://localhost:8082
```

Use this page to paste a JWT token from the auth service and load secured card data.

---

## API quick test

The following flow has been verified locally:

1. Register a user.
2. Log in and receive a JWT token.
3. Create a card account.
4. Authorize a purchase using the card ID.
5. Confirm successful HTTP `200` and `201` responses.

---

### Register user

```bash
curl -X POST http://localhost:8081/api/v1/auth/register \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "analyst@example.com",
    "password": "Password123!",
    "fullName": "Credit Analyst"
  }'
```

Expected result: a JSON response containing an `accessToken`.

---

### Login and capture JWT token

```bash
TOKEN=$(curl -s -X POST http://localhost:8081/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "analyst@example.com",
    "password": "Password123!"
  }' | jq -r .accessToken)

echo $TOKEN
```

The token should be a long JWT string.

Important shell syntax:

```bash
TOKEN="your-token-here"
```

Do not use spaces around `=`.

Incorrect:

```bash
TOKEN = "your-token-here"
```

---

### Create a card account and capture card ID

```bash
CARD_ID=$(curl -s -X POST http://localhost:8082/api/v1/cards \
  -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' \
  -d '{
    "customerId": "CUST-1001",
    "cardholderName": "Credit Analyst",
    "creditLimit": 5000.00
  }' | jq -r .id)

echo $CARD_ID
```

Expected result: a UUID card ID.

Example card creation response:

```json
{
  "id": "9971d8bb-bbf1-4126-b095-c24416348440",
  "customerId": "CUST-1001",
  "cardholderName": "Credit Analyst",
  "creditLimit": 5000.00,
  "availableCredit": 5000.00,
  "maskedPan": "411111******8826",
  "status": "ACTIVE",
  "createdAt": "2026-05-17T13:49:59.104571Z"
}
```

Expected HTTP status:

```text
HTTP/1.1 201 Created
```

---

### Authorize a purchase

```bash
curl -i -X POST http://localhost:8082/api/v1/authorizations \
  -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' \
  -d "{
    \"cardId\": \"$CARD_ID\",
    \"merchantName\": \"Target Hopkins\",
    \"amount\": 42.75,
    \"currency\": \"USD\"
  }"
```

Expected result:

```text
HTTP/1.1 200
```

Important: the authorization request uses:

```json
{
  "cardId": "..."
}
```

It does not use:

```json
{
  "cardAccountId": "..."
}
```

---

### Test an authorization above available credit

```bash
curl -i -X POST http://localhost:8082/api/v1/authorizations \
  -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' \
  -d "{
    \"cardId\": \"$CARD_ID\",
    \"merchantName\": \"Best Buy Hopkins\",
    \"amount\": 6000.00,
    \"currency\": \"USD\"
  }"
```

This should produce a declined authorization response because the card has a credit limit of `5000.00`.

---

## Incident note API

Create an incident note:

```bash
curl -i -X POST http://localhost:8082/api/v1/incidents \
  -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' \
  -d '{
    "severity": "P2",
    "summary": "Authorization latency spike",
    "rootCause": "Redis unavailable in local test",
    "resolution": "Fallback to database query path validated"
  }'
```

The incident API represents a realistic production-support workflow for recording issue summaries, root causes, and resolutions.

---

## Tests

Run all tests:

```bash
mvn clean test
```

Package the auth service without running tests:

```bash
mvn -f auth-service/pom.xml -DskipTests package
```

Package the card service without running tests:

```bash
mvn -f card-service/pom.xml -DskipTests package
```

Optional full verification:

```bash
mvn clean verify
```

---

## Docker commands

Start the full stack:

```bash
docker compose up --build
```

Start only infrastructure:

```bash
docker compose up -d postgres mongo redis
```

Stop everything:

```bash
docker compose down
```

Stop everything and remove volumes:

```bash
docker compose down -v
```

View running containers:

```bash
docker compose ps
```

View service logs:

```bash
docker compose logs auth-service
docker compose logs card-service
docker compose logs postgres
docker compose logs mongo
docker compose logs redis
```

Follow logs:

```bash
docker compose logs -f auth-service
docker compose logs -f card-service
```

---

## Kubernetes manifests

Kubernetes manifests are included under:

```text
k8s/
```

Included examples:

```text
k8s/auth-service.yaml
k8s/card-service.yaml
```

These manifests demonstrate how the services could be deployed with environment-based configuration, service definitions, and containerized Spring Boot applications.

---

## CI/CD

GitHub Actions workflow is located at:

```text
.github/workflows/ci.yml
```

The CI pipeline is designed to validate the Maven build and test workflow on pull requests and pushes.

---

## Security notes

- JWT secret is externalized through environment configuration.
- Passwords are hashed with BCrypt.
- Card PAN is not stored directly.
- The card service generates a masked display number and tokenized surrogate.
- Role-based controls separate application permissions.
- Validation is applied at API boundaries with DTOs.
- Correlation IDs are included for request tracing and support diagnostics.
- Local secrets belong in `.env`, not in Git.

---

## Production support story to explain in interviews

This project includes an `IncidentLog` document model and an API for incident triage notes.

A realistic production issue flow:

1. Customer authorization failures are reported.
2. Support checks `/actuator/health`, readiness, and liveness endpoints.
3. Logs are filtered by `X-Correlation-Id`.
4. PostgreSQL, MongoDB, and Redis health are checked.
5. Incident details are recorded with severity, root cause, and resolution.
6. A regression test is added before the fix is merged.
7. The fix is validated through CI/CD before deployment.

---

## Interview talk track

This project can be explained as:

> A Spring Boot microservices platform that simulates credit-card account management and transaction authorization. It includes JWT-based authentication, PostgreSQL-backed card persistence, MongoDB-backed incident notes, Redis caching, Docker Compose infrastructure, Kubernetes manifests, GitHub Actions CI, and production-support patterns such as correlation IDs, actuator health checks, and incident triage workflows.

Key talking points:

- Designed as separate `auth-service` and `card-service` microservices.
- Uses JWT to secure card APIs.
- Uses PostgreSQL for transactional card data.
- Uses MongoDB for incident/support documentation.
- Uses Redis for caching.
- Includes actuator endpoints for service health.
- Includes Docker Compose for local infrastructure.
- Includes Kubernetes manifests for deployment readiness.
- Includes GitHub Actions for CI validation.
- Demonstrates production-support thinking, not just CRUD.

---

## Verified local demo flow

The project has been verified locally with the following flow:

```text
1. Start PostgreSQL, MongoDB, and Redis with Docker Compose.
2. Run AuthServiceApplication in IntelliJ.
3. Run CardServiceApplication in IntelliJ.
4. Confirm readiness/liveness endpoints are UP.
5. Register a user through auth-service.
6. Login and receive a JWT token.
7. Create a secured card account through card-service.
8. Authorize a purchase using the generated card ID.
9. Confirm successful HTTP 200/201 responses.
```

---

## Git workflow

Initialize Git locally:

```bash
git init
```

Check status:

```bash
git status
```

Stage files:

```bash
git add .
```

Commit:

```bash
git commit -m "Initial commit: credit card processing microservices platform"
```

Rename branch to main:

```bash
git branch -M main
```

Add GitHub remote:

```bash
git remote add origin https://github.com/<your-github-username>/card-processing-platform.git
```

Push to GitHub:

```bash
git push -u origin main
```

After editing README directly on GitHub, pull the update locally:

```bash
git pull origin main
```

Check local repo status:

```bash
git status
```

---

## Repository status

This project is intended as a portfolio-grade backend system for Java/Spring Boot roles involving:

- enterprise Java development
- REST API design
- microservices
- authentication and authorization
- relational database design
- production support
- Docker-based development
- CI/CD readiness
- cloud-native deployment patterns

---

## License

This project is provided for portfolio and educational purposes.
