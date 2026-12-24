# Bounded agent workflow

Run with the ai profile and Ollama as described in local-ai.md. Create a synthetic case and POST /api/v1/ai/workflows/{id}. The supervisor executes onboarding, risk, policy analysis, basic evaluation and reporting in a fixed sequence. It preserves deterministic risk and requires human review even when inference fails. Only policy analysis calls an LLM; other stages are deterministic. No autonomous planning or independent LLM agents are claimed.

## MCP
Run separately with the mcp profile: mvn spring-boot:run -Dspring-boot.run.profiles=mcp . The Spring AI WebMVC MCP server exposes two read-only synthetic policy tools over SSE (default /sse). It binds to loopback and is intended for trusted local MCP clients only. Do not combine with the local authentication profile; authenticated MCP is not implemented. No customer data, write tools or approval actions are exposed. MCP client integration and protocol smoke tests remain pending; the supervisor does not yet invoke MCP remotely.

Basic evaluation checks output presence, not citation validity or factual correctness. Durable audit, richer evaluation and analyst approval remain future work.
