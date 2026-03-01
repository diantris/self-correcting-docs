# Project Instructions: Self-Correcting Docs

## 1. System Overview
**Project Name:** Self-Correcting Docs
**Objective:** High-maturity RAG (Retrieval-Augmented Generation) system designed to ingest multi-language external codebases, store them in a vector database, and utilize a stateful agentic loop to generate and verify technical documentation.

### Architecture Stack
- **Provider (Backend):** Java 25 / Spring Boot 4.x / Spring AI.
- **Consumer (AI Agent):** Python 3.14+ / LangGraph / LangChain.
- **Vector Storage:** ChromaDB.
- **Contract Testing:** Pact (Cross-language Python/Java).
- **Evaluation Framework:** Ragas (Automated Faithfulness and Relevancy scoring).

---

## 2. Global Engineering Standards

### 2.1 Monorepo Constraints
- Maintain strict logical separation between `/code-ingestion-service` and `/documentation-agent`.
- Shared definitions (OpenAPI, Pact JSON) must reside in the `/contracts` directory.
- Infrastructure orchestration (Docker, DB initialization) must reside in `/infrastructure`.

### 2.2 Communication Protocol
- Java Backend endpoints must be verified against the Pact contracts defined by the Python Consumer.
- Use language-neutral terminology in API schemas (e.g., `entityName` instead of `className`, `sourceText` instead of `codeString`).

---

## 3. Implementation Guidelines

### 3.1 Java Backend (Ingestor)
- **Patterns:** Implement functional programming paradigms where applicable.
- **Parsing:** Utilize AST-based parsing (e.g., Tree-sitter) for language-agnostic code analysis.
- **Endpoints:** All REST controllers must align with the Jackson serialization requirements defined in the shared contracts.
- **Concurrency:** Ensure non-blocking I/O when performing heavy file-system crawls or database writes.

### 3.2 Python Agent (Writer/Evaluator)
- **Workflow:** Use LangGraph to manage the state machine (Ingestion -> Generation -> Evaluation -> Correction).
- **Typing:** Enforce strict Type Hinting (PEP 484) across all modules.
- **Async:** Utilize `asyncio` for all network-bound operations (LLM calls, API requests).
- **Evaluation:** Implement a mandatory "Truth Loop" node. Generations must be rejected if the Ragas Faithfulness score is below 0.85.

---

## 4. QA and Definition of Done (DoD)

### 4.1 Testing Requirements
- **Contract Verification:** Backend PRs must pass `pact-jvm` verification against the latest consumer pact (if one exists).
- **Mocking:** Use WireMock within the `testing` suite to simulate malformed code or service timeouts.
- **Validation:** Every documentation output must include a "Traceability ID" linking back to the source code coordinates (file path and line range).

### 4.2 Security and Performance
- All API endpoints must undergo automated OWASP ZAP scanning.
- Ingestion latency must be benchmarked using k6 scripts located in `/testing/performance`.

---

## 5. Directory Structure Reference
- `/code-ingestion-service`: Spring Boot source, parsers, and crawlers.
- `/documentation-agent`: LangGraph state definitions and LLM prompt templates.
- `/testing`: Pact consumer tests, Ragas evaluation scripts, and performance suites.
- `/contracts`: Central repository for Pact JSON files and OpenAPI specifications.
- `/infrastructure`: Docker Compose, database volume configurations, and environment variables.
