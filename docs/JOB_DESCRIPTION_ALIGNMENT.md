# Job Description Alignment

| Requirement | Project evidence |
|---|---|
| Core Java | Explicit domain models, exceptions, UUIDs, BigDecimal money handling, services, immutable DTO records |
| Spring Boot | Two independent Spring Boot services with auto-configuration and dependency injection |
| Microservices | Separate auth-service and card-service with independent ports and Docker images |
| REST APIs | `/api/v1/auth`, `/api/v1/cards`, `/api/v1/authorizations`, `/api/v1/transactions`, `/api/v1/incidents` |
| Spring Data JPA/Hibernate | PostgreSQL-backed `AppUser`, `CardAccount`, and `CardTransaction` |
| Spring Security | BCrypt password hashing, JWT issuing, JWT validation, role-based authorization |
| Swagger/OpenAPI | springdoc OpenAPI UI enabled per service |
| PostgreSQL | Docker Compose service and JPA runtime configuration |
| MongoDB | Incident triage document store |
| Redis | Cache configuration for card account reads |
| Testing | JUnit, Spring MVC, Mockito tests |
| DevOps/CI-CD | Maven, Dockerfiles, Docker Compose, Kubernetes manifests, GitHub Actions |
| Production support | Incident API, correlation IDs, health checks, Prometheus metrics |
| Frontend basics | Static HTML/CSS/JavaScript support console in card-service |
