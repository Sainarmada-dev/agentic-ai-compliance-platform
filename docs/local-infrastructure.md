# Local infrastructure (no cloud account)

Use Java 21, Maven and Docker Compose. Set KEYCLOAK_ADMIN_PASSWORD to a locally chosen password, then run docker compose -f compose.infrastructure.yml up -d.

In Keycloak at http://localhost:8081 create realm compliance, an OIDC client, client scopes cases.read and cases.write, and an audience mapper for compliance-api. Assign scopes to authorized clients/users and obtain a token using an appropriate OIDC flow. Run mvn spring-boot:run -Dspring-boot.run.profiles=local and send the token as Authorization: Bearer. GET requires cases.read; POST requires cases.write. The default demo profile is intentionally unauthenticated and must only be used on a trusted local machine with synthetic data.

MongoDB persists cases; Kafka publishes case IDs only. Publication is best effort, not transactional. Durable outbox, audit history, service separation and infrastructure integration tests are future work. Compose uses development-only settings and must not be exposed publicly. No AWS account is required.
