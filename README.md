# Spring Boot Microservices Toolkit

Early-stage educational reference project for Java backend developers. The initial version demonstrates a single Spring Boot order service, atomic in-memory idempotency and interchangeable shipping strategies. It is not a production system or a deployed microservices platform.

## Run locally
Prerequisites: JDK 17 and Maven 3.6.3 or later.

```sh
mvn verify
mvn spring-boot:run
curl -X POST http://localhost:8080/orders -H 'Content-Type: application/json' -H 'Idempotency-Key: demo-1' -d '{"product":"book","quantity":2}'
```
Repeat the request to receive the same order ID. Change the quantity with the same key to receive HTTP 409. Invalid input returns HTTP 400. Successful requests return HTTP 200.

## Roadmap
- [x] Initial order API and in-memory idempotency example
- [x] Strategy pattern example and test source
- [ ] Persistent idempotency and expiration
- [ ] Kafka, Saga and transactional outbox
- [ ] API gateway, resilience, authentication and observability
- [ ] Containerized multi-service examples

See [architecture notes](docs/architecture.md). GitHub Actions is configured to run Maven verification. No adoption or download metrics are claimed. Contributions and feedback are welcome. Apache-2.0 licensed.
