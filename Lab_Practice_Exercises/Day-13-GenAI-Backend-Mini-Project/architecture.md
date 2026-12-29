# Backend mini project architecture

        ```mermaid
        flowchart TD
          Client --> GW[API Gateway :8080]
          GW --> S[Student Service :8081]
          GW --> C[Course Service :8082]
          GW --> M[Marks Service :8083]
          GW -.Service discovery.-> E[Eureka :8761]
          S -.Register.-> E
          C -.Register.-> E
          M -.Register.-> E
          S -->|Feign + Circuit Breaker| C
          S --> SS[(day13_studentdb)]
          C --> CS[(day13_coursedb)]
          M --> MS[(day13_marksdb)]
          S -->|Publish registration| K[Kafka: student-events]
          K -->|Consume and upsert| M
        ```
        Each service owns its own MySQL schema. Gateway resolves routes via Eureka and does not query databases. Feign calls use discovery and Resilience4J provides a fallback if Course is unavailable. Kafka asynchronously delivers registrations to Marks Service; a consumer can read history and upsert each student ID. Swagger provides HTTP contracts, and unit tests exercise validation, service logic and failure behavior independently of the database.
