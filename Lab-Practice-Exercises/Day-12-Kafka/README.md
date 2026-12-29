# Day-12 — Kafka producer publishes student registration; Marks Service consumes and persists events.

## Exercises and implementation
Kafka producer publishes student registration; Marks Service consumes and persists events.
Each project has its own pom.xml; model records, JDBC repositories, service and REST controllers are under `src/<service>/src/main/java/com/saalif/wtn/`. Services persist independently; no shared database tables across services.
Discovery server and Feign client are included. Spring Cloud 2026.0.1 is the version selected by start.spring.io for Boot 4.2.1.
Gateway maps /api/students, /api/courses and /api/marks to discovery names using StripPrefix=1.
CourseLookupService configures 50% failure rate, 2 calls minimum, 4-call window, 10-second open duration and 2 half-open probes.
StudentEventProducer and StudentEventConsumer implement the student-events workflow.
## Run
Ports: Student 8081, Course 8082, Marks 8083, Eureka 8761, Gateway 8080. Boot 4.2.1, Java 21. 
Start Kafka 4.x before starting services. In a local Kafka distribution, run (first time only):
```bash
KAFKA_CLUSTER_ID="$(bin/kafka-storage.sh random-uuid)"
bin/kafka-storage.sh format --standalone -t "$KAFKA_CLUSTER_ID" -c config/server.properties
bin/kafka-server-start.sh config/server.properties
# In another terminal:
bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --if-not-exists --topic student-events --partitions 1 --replication-factor 1
```
The Student producer also declares the topic through KafkaAdmin. A registration is acknowledged by Kafka before the database transaction returns; broker errors return 503. The Marks consumer upserts received events into `student_registrations`, so retries do not duplicate a row. This demo is not a distributed transaction: production would use an outbox.
1. Install/start MySQL 8.x (port 3306) with a user authorized to create isolated schemas for this exercise; export `DB_USERNAME` and `DB_PASSWORD` before launch.
2. From this folder, run `mysql -u "$DB_USERNAME" -p < database/schema.sql`, then `mysql -u "$DB_USERNAME" -p < database/data.sql`. Password is prompted securely. Optional DB_HOST and DB_PORT environment variables override localhost:3306.
3. Run `mvn clean package` (JDK21, Maven 3.9.x). For each line below start a separate terminal with the same database environment variables.
```bash
java -jar src/eureka-server/target/eureka-server-1.0.0.jar
java -jar src/course-service/target/course-service-1.0.0.jar
java -jar src/marks-service/target/marks-service-1.0.0.jar
java -jar src/student-service/target/student-service-1.0.0.jar
java -jar src/api-gateway/target/api-gateway-1.0.0.jar
```
Start Eureka first (where present), then Course/Marks/Student, and Gateway last. Wait for registry to show service names. Run only one lab at a time to avoid port conflicts. No database passwords are committed.
## API examples
- Student: `GET http://localhost:8080/api/students`, `POST http://localhost:8080/api/students` with `{"studentName": "Nila Sen", "department": "CSE", "email": "nila@example.edu", "marks": 82.5}`; `GET/PUT/DELETE http://localhost:8080/api/students/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.
- Course: `GET http://localhost:8080/api/courses`, `POST http://localhost:8080/api/courses` with `{"courseName": "Operating Systems", "credits": 4}`; `GET/PUT/DELETE http://localhost:8080/api/courses/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.
- Mark: `GET http://localhost:8080/api/marks`, `POST http://localhost:8080/api/marks` with `{"studentId": 1, "courseId": 1, "marks": 89.0}`; `GET/PUT/DELETE http://localhost:8080/api/marks/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.
- Open Eureka dashboard at `http://localhost:8761`. `curl -H "Accept: application/json" http://localhost:8761/eureka/apps` lists registered applications. Wait for discovery before Feign calls.
- Compare `curl http://localhost:8081/students` with `curl http://localhost:8080/api/students`; gateway strips /api and resolves the service by logical name through Eureka.
- Circuit check: `GET /api/students/circuit/state`; initially CLOSED. Stop Course Service, call `GET /api/students/1/courses` at least twice until OPEN. The response includes `available:false` and the state. After 10 seconds state is HALF_OPEN. Restart Course, wait for discovery, issue two successful course calls, then inspect state CLOSED. If discovery takes longer, wait for registry update and half-open window again.
- Create a student through the gateway, then query `GET /api/marks/registrations` after Kafka delivery. Look for the created ID and matching fields. Event records are historical and persist after student deletion.

Import [Postman collection](postman/collection.json) for automated repeatable CRUD and the special endpoints above. Base URLs and request bodies are real; the returned IDs are saved as collection variables.
## Output and screenshots
Actual verification is reported in [verification/](verification/). **Actual offline MySQL 8.4.10 SQL execution passed:** all three isolated schemas and seed tables created and counted; see [offline SQL results](verification/mysql-offline-results.txt). **MySQL runtime is currently blocked in the cloud:** the official MySQL 8.4.10 server initialized, but the managed environment rejected Unix socket creation (Operation not permitted). Even the authorized local-only retry was denied. No H2 or in-memory substitute was used. Run the database/API procedures on a machine supporting local MySQL. Offline SQL output is genuine and linked above. **Full Maven reactor BUILD SUCCESS and 3/3 JUnit tests passed** (real circuit breaker state test with mock Feign; mocked KafkaTemplate producer and JdbcTemplate consumer tests verify assigned-ID payload and idempotent upsert). See [build and tests](verification/build.txt). **Actual Kafka transport test passed:** Apache Kafka 4.4.0 local broker started, student-events topic created, and a JSON audit event produced and read unchanged from partition 0. See [Kafka CLI transport proof](verification/kafka-broker-smoke.txt); no app-to-app integration claim. No MySQL-backed Java API execution is claimed until a real database listener is available.
Postman graphical screenshots are **pending**; collection JSON is provided separately. Do not substitute CLI output for mandatory screenshots.
Capture, after local execution, real Postman GET/POST/PUT/DELETE for Student, Course and Marks. Include MySQL schema/table output. Also capture actual Eureka dashboard listing all three services and Feign call. Capture gateway and direct calls. Capture OPEN/fallback, HALF_OPEN and CLOSED states. Capture Kafka topic, actual producer/consumer output and Marks registration response.

## Viva: explain it in your own words
1. **What is a Kafka producer?** Publishes student registration events to student-events.
2. **What is a consumer group?** Consumers sharing a group coordinate delivery by partition.
3. **Why use an ID key?** Stable ID differentiates student messages and routes same keys consistently.
4. **How are duplicate events handled?** Marks consumer upserts by student ID.
5. **Is DB and Kafka atomic?** Not a distributed atomic transaction; use outbox for production.
