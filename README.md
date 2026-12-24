# Agentic AI Compliance Platform

[![Java CI](https://github.com/Sainarmada-dev/agentic-ai-compliance-platform/actions/workflows/ci.yml/badge.svg)](https://github.com/Sainarmada-dev/agentic-ai-compliance-platform/actions/workflows/ci.yml)

A Java 21 and Spring Boot portfolio project for synthetic onboarding, explainable risk assessment and a future agentic AI compliance workflow.

**Phase 1:** deterministic scoring and REST APIs. Spring AI, MCP, RAG, AWS, authentication and persistence are planned, not implemented. This is an educational prototype, not regulatory AML/KYC screening. Use synthetic data only.

## Run locally

Requires Java 21 and Maven 3.9+, or Docker Compose.

```bash
mvn clean verify
mvn spring-boot:run
# Alternatively: docker compose up --build
```

```bash
curl -X POST http://localhost:8080/api/v1/cases -H 'Content-Type: application/json' -d '{"customerName":"Demo Customer","customerType":"CORPORATE","countryCode":"IN","politicallyExposed":true}'
```

Expected score: 55, MEDIUM, PENDING_HUMAN_REVIEW.

| Endpoint | Purpose |
|---|---|
| POST /api/v1/cases | Create synthetic case |
| GET /api/v1/cases | List cases |
| GET /api/v1/cases/{id} | Retrieve case |
| GET /actuator/health | Health check |

```mermaid
flowchart LR
  Client --> REST[Spring Boot REST API]
  REST --> Cases[In-memory case service]
  Cases --> Risk[Explainable synthetic scoring]
  Risk --> Review[Pending human review]
```

## Roadmap

- [x] REST foundation, synthetic scoring, unit and API tests, Docker and CI configuration.
- [ ] Persistence, OIDC/RBAC and audit logs.
- [ ] Spring AI, Ollama and AWS Bedrock adapters.
- [ ] RAG with cited synthetic policies.
- [ ] MCP tools and supervisor/specialized agents.
- [ ] Prompt evaluation, reporting, Kafka, observability and Terraform.

See [architecture](docs/architecture.md). Never use real customer or employer data. No automated approval or regulatory accuracy is claimed.
