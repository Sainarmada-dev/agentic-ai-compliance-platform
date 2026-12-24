# Local portfolio demonstration

Start Ollama and the backend with the ai profile as in local-ai.md. In frontend run npm install and npm run dev, then open http://127.0.0.1:5173. Create a synthetic case, generate a report and acknowledge analyst review. The optional bearer token is kept in component memory; no login flow is implemented. For local,ai profiles configure cases.read, cases.write and cases.review scopes.

Reports include deterministic risk, retrieved policy IDs, model narrative, basic citation checks and timestamped audit events. Acknowledgement is not approval. Reports and audit history are in-memory, not durable or tamper-proof. Citation checking does not establish factual correctness. Prompt injection defense is limited to controlled inputs and instructions.

For monitoring in the standalone demo, set GRAFANA_ADMIN_PASSWORD and run docker compose -f compose.monitoring.yml up -d. Prometheus scrapes the host app at port 8080; Grafana at port 3001 has a provisioned datasource. For authenticated profiles configure a metrics.read bearer token securely in Prometheus before scraping. Do not expose demo services publicly.

CI builds Java and TypeScript independently. Live end-to-end inference, MCP protocol, Kafka/Mongo/Keycloak integration, persistent vector storage, durable audit, transactional outbox, independent microservices, full OIDC frontend and cloud deployment remain unverified or pending. No AWS account is needed.
