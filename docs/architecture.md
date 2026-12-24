# Architecture

Phase 1 separates HTTP validation, immutable domain records, in-memory case storage and deterministic risk scoring. Scores are capped at 100 and every result is pending human review. Country code is not a scoring factor.

## Limitations
Data disappears on restart. There is no authentication, persistent audit log, LLM or actual agent yet. Run locally using synthetic data only. The rule weights are invented and unsuitable for real decisions.

## Planned architecture
- Identity: OIDC and scoped authorization.
- Onboarding: persistent workflow and Kafka events.
- AI orchestration: Spring AI supervisor and bounded specialized agents.
- Policy retrieval: versioned synthetic documents, citations and RAG.
- MCP: narrowly scoped tools with authorization and audit.
- Evaluation: reproducible prompt quality and grounding tests.
- Reporting: aggregate risk metrics and redaction.
- Infrastructure: AWS Bedrock, ECS, CloudWatch and Terraform.

Retrieved text must be treated as untrusted input; human review remains mandatory. No proprietary data or credentials belong in this repository.
