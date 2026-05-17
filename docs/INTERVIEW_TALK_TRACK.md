# Interview Talk Track

Use this project to explain how you think like a Java Application Development Engineer.

## 60-second summary

I built a credit-card-processing portfolio platform with two Java 21 Spring Boot microservices. The auth service owns user registration and JWT issuing. The card service owns card accounts, purchase authorizations, transaction history, and incident triage notes. It uses PostgreSQL for relational card and transaction data, MongoDB for incident documents, Redis for read caching, Spring Security for JWT-based API protection, OpenAPI for documentation, and Docker/Kubernetes/GitHub Actions for DevOps.

## Design decisions

- I separated authentication from card-domain APIs because identity and card processing evolve independently.
- I used DTOs at API boundaries to avoid exposing persistence entities directly.
- I avoided storing real PAN values; the service stores a masked display number and a token surrogate.
- I added correlation IDs and incident notes because this role includes production support and RCA.
- I included tests at both controller and service levels to show regression-safety thinking.

## Future enhancements

- Add Kafka for authorization events.
- Add outbox pattern for reliable event publishing.
- Add OAuth2 resource server integration with an enterprise identity provider.
- Add Flyway migrations instead of development-time `ddl-auto=update`.
- Add Grafana dashboards and ELK log aggregation.
