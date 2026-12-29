# GenAI assistance disclosure and verification
This project uses AI-assisted development (permitted by the instructor). The following is a genuine record of assistance and what was subsequently checked; it is not a fabricated chat transcript.

## Architecture and implementation
Prompt: "Build complete original student-readable real backend microservices (Eureka, gateway, auth/user, property, search, enquiry, visit, notification), MySQL schemas, JWT roles and ownership, image upload, Kafka notifications/search events, Feign + Resilience4J and proper ports/API."
Response summary: separated each bounded context into its own Spring Boot application and schema; selected Spring Boot 4.2.1 / Spring Cloud 2026.0.1 from actual Spring Initializr metadata, reused shared security/event DTOs, and kept a single local gateway contract. The frontend agent received the exact endpoints before implementation.

## Code review
Question: What should happen when a customer tries to reserve an occupied visit slot or an agent edits another agent's property?
AI analysis: check ownership/role using JWT claims, and use a database unique constraint as the final booking concurrency guard. Application checks alone can race. Implemented `slot_key` unique constraint and JWT ownership service methods. JUnit tests cover these cases; the real smoke script also exercises them against the application when infrastructure is available.

## Test planning
Question: How to demonstrate a real acceptance scenario without fixed IDs or fake evidence?
AI analysis: register fresh identities, save returned IDs/tokens, create a listing, wait for actual search projection, upload image bytes, schedule and confirm a visit, poll notification records and check admin responses. Implemented `scripts/smoke.py`. No result is claimed until that script actually completes.

## Debugging and limitations
The cloud computer can compile Java but MySQL server startup was blocked by the environment's socket permission. Do not substitute H2 because the assignment requires MySQL. MySQL/Kafka integration is reproducible on a suitable desktop using the provided infrastructure configuration and real acceptance script.
