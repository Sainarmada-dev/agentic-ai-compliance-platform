# Agentic AI Compliance Platform

[![Java CI](https://github.com/Sainarmada-dev/agentic-ai-compliance-platform/actions/workflows/ci.yml/badge.svg)](https://github.com/Sainarmada-dev/agentic-ai-compliance-platform/actions/workflows/ci.yml)

A Java 21 and Spring Boot portfolio project for synthetic onboarding, explainable risk assessment and a future agentic AI compliance workflow.

**Phase 1:** deterministic scoring and REST APIs. Spring AI, MCP, RAG, AWS are planned, not implemented. Optional local infrastructure profile adds MongoDB, Kafka and OIDC. This is an educational prototype, not regulatory AML/KYC screening. Use synthetic data only.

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
- [x] Optional MongoDB persistence, Kafka event publishing and OIDC/RBAC configuration.
- [ ] Durable audit logs and transactional outbox.
- [ ] Spring AI and Ollama; optional AWS Bedrock adapter.
- [ ] RAG with cited synthetic policies.
- [ ] MCP tools and supervisor/specialized agents.
- [ ] Prompt evaluation, reporting, Kafka, observability and Terraform.

See [architecture](docs/architecture.md). Never use real customer or employer data. No automated approval or regulatory accuracy is claimed.

## Local infrastructure profile

See [local infrastructure guide](docs/local-infrastructure.md). No AWS account is required.

## Local AI and RAG (optional)

See [AI guide](docs/local-ai.md) for Ollama setup, model downloads and API usage. The `ai` profile uses real local inference; no AWS credentials are needed. CI uses test doubles, not live model downloads.

## Agent workflow and MCP

See [agent workflow](docs/agents.md) for the bounded supervisor and optional synthetic-policy MCP server.

## Portfolio demo

See [portfolio guide](docs/portfolio.md) for governance, dashboard and metrics. No AWS account is needed. All records and policies are synthetic.
