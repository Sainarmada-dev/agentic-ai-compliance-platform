# Local AI and retrieval

No cloud credentials or paid API keys are needed. Install Docker and Java 21/Maven, then:

    docker compose -f compose.ai.yml up -d
    docker compose -f compose.ai.yml exec ollama ollama pull qwen2.5:3b
    docker compose -f compose.ai.yml exec ollama ollama pull nomic-embed-text
    mvn spring-boot:run -Dspring-boot.run.profiles=ai

Create a synthetic case via POST /api/v1/cases, then POST /api/v1/ai/cases/{id}/analysis. For authenticated infrastructure use profiles local,ai together and a cases.read token.

Spring AI invokes Ollama chat and embedding models. Five versioned synthetic policy snippets are embedded lazily in memory, ranked by cosine similarity, and supplied as context. Retrieved policy IDs are returned separately from the untrusted model narrative. The model cannot change risk score or decision status. No customer name is sent to the model.

The default demo is unauthenticated: run on a trusted machine only. Model output is advisory, may hallucinate, and requires analyst review. This is not real AML/KYC guidance. Live inference requires downloaded models and sufficient RAM; CI only verifies deterministic code and does not validate actual model quality. Persistent vector storage, agent orchestration, MCP, evaluation and citation validation remain future work.
