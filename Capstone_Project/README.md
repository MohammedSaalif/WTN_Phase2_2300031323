# Real Estate Property Management System — WTN Capstone

**Mohammed Saalif Udyawar · 2300031323 · Batch 1**

An educational real-estate platform where agents or owners manage listings and customers search, view, enquire and schedule site visits. Administrators can view aggregate activity. The frontend is React; the backend consists of seven Spring Boot business services plus Eureka and Spring Cloud Gateway.

## Technology and folder map
- Java 21, Spring Boot 4.2.1, Spring Cloud 2026.0.1 (official Initializr compatible pair), Maven, Spring Data JPA/MySQL 8.4, Spring Security bearer JWT/BCrypt, Kafka 4.4, Feign, Resilience4J, Springdoc OpenAPI.
- `eureka-server/ :8761`; `api-gateway/ :8080`; `auth-service/ :8081`; `user-service/ :8082`; `property-service/ :8083`; `search-service/ :8084`; `enquiry-service/ :8085`; `visit-service/ :8086`; `notification-service/ :8087`.
- `Backend/common/` shared validation/error/security/event contracts; `Backend/database/` schema/data and grants; `Frontend/` SPA; `Backend/postman/` collection; `Backend/scripts/` startup and real acceptance; `documentation/` diagrams, API and demo; `screenshots/` genuine evidence only.

## Run locally
Requires JDK 21, Maven, Node LTS and actual MySQL and Kafka (Docker Compose optional). Do not use H2.

```bash
cp Backend/.env.example .env
# Edit .env: generate your own DB_PASSWORD, MYSQL_ROOT_PASSWORD, JWT_SECRET (32+ bytes),
# ADMIN_PASSWORD and DEMO_AGENT_PASSWORD (each 8+ chars); do not share/commit them.
set -a; . ./.env; set +a
docker compose -f Backend/docker-compose.yml up -d
mvn -f Backend/pom.xml clean package
./Backend/scripts/start-local.sh
```

If using separately installed servers, execute `Backend/database/schema.sql` with a MySQL administrator, grant the application account rights to the seven schemas, and execute `Backend/database/data.sql` only on a fresh demo database with both admin/demo-agent bootstrap environment variables configured. The default seed property agent ID 2 assumes the first auth accounts are admin ID 1 and agent ID 2; alternatively skip seed data and create a property through the real agent UI. Start Kafka on localhost:9092 and use environment variables in `Backend/.env.example`.

Open Eureka at http://localhost:8761. Wait for service registrations. In a separate terminal, follow `Frontend/README.md` to start the React app. Gateway is http://localhost:8080/api. Use the admin/demo-agent credentials you configured privately, or register a customer/agent normally. Self-registration cannot create an administrator.

## Evidence and evaluation
- Unit tests: `mvn -f Backend/pom.xml test`.
- Real backend acceptance: `python3 Backend/scripts/smoke.py` after all services are up and ADMIN_EMAIL/ADMIN_PASSWORD are exported. This script uses live requests and asserts HTTP status and data. It never fabricates output.
- Import Postman collection, set its local variables, and run requests with live API before capturing genuine screenshots.
- [Architecture](documentation/architecture.md) · [ER and database](documentation/database-design.md) · [API](documentation/api.md) · [Events](documentation/events.md) · [Testing](documentation/testing.md) · [Demo and viva](documentation/demo.md) · [GenAI notes](genai-notes.md).

Verification: all nine backend services compiled and packaged, 14 backend JUnit/Mockito/MockMvc tests passed, MySQL 8.0.41 and Kafka 4.4.0 KRaft live end-to-end acceptance passed (`Backend/scripts/smoke.py`: 38/38 assertions; Newman `Backend/postman/collection.json`: 33 requests, 37 assertions, 0 failures), and live localhost browser screenshots were captured across customer, agent, and admin workflows. See [documentation/evidence.md](documentation/evidence.md) and `screenshots/`. Postman Desktop GUI screenshots and live Swagger UI screenshot remain pending.
