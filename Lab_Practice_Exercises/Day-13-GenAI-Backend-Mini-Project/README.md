# Day-13 — Complete backend mini project with Swagger/OpenAPI, independent services, discovery, gateway, circuit breaker, Kafka, MySQL and JUnit/Mockito.

## Exercises and implementation
Complete backend mini project with Swagger/OpenAPI, independent services, discovery, gateway, circuit breaker, Kafka, MySQL and JUnit/Mockito.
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
- Swagger: `http://localhost:8081/swagger-ui/index.html`, port 8082, port 8083; JSON docs at `/v3/api-docs`. Run `mvn test` for unit tests with Mockito and JUnit. See [GenAI notes](genai-notes.md) and [architecture](architecture.md).

Import [Postman collection](postman/collection.json) for automated repeatable CRUD and the special endpoints above. Base URLs and request bodies are real; the returned IDs are saved as collection variables.
## Output and screenshots
Actual verification is reported in [verification/](verification/). **Actual offline MySQL 8.4.10 SQL execution passed:** all three isolated schemas and seed tables created and counted; see [offline SQL results](verification/mysql-offline-results.txt). The three queries in database/verification.sql were executed and verified against the real initialized schema. **MySQL runtime is currently blocked in the cloud:** the official MySQL 8.4.10 server initialized, but the managed environment rejected Unix socket creation (Operation not permitted). Even the authorized local-only retry was denied. No H2 or in-memory substitute was used. Run the database/API procedures on a machine supporting local MySQL. Offline SQL output is genuine and linked above. **Full Day13 Maven reactor BUILD SUCCESS** (Eureka, Course, Marks, Student and API Gateway packaged); **10/10 JUnit/Mockito tests passed**, with no errors or skips. See [build evidence](verification/build.txt) and [unit tests](verification/unit-tests.txt). Swagger/OpenAPI dependencies and routes are included in the packaged source; actual Swagger UI and database-connected API calls remain pending. Broker preflight for this topic is recorded in [Day-12 actual Kafka transport verification](../Day-12-Kafka/verification/kafka-broker-smoke.txt); end-to-end Student/Marks event persistence remains blocked by the MySQL listener. No MySQL-backed Java API execution is claimed until a real database listener is available.
Postman graphical screenshots are **pending**; collection JSON is provided separately. Do not substitute CLI output for mandatory screenshots.
Capture, after local execution, real Postman GET/POST/PUT/DELETE for Student, Course and Marks. Include MySQL schema/table output. Also capture actual Eureka dashboard listing all three services and Feign call. Capture gateway and direct calls. Capture OPEN/fallback, HALF_OPEN and CLOSED states. Capture Kafka topic, actual producer/consumer output and Marks registration response. Capture Swagger and JUnit/Mockito results.

## Viva: explain it in your own words
1. **What owns Student data?** Student service and day13_studentdb.
2. **What does Swagger describe?** OpenAPI documents HTTP routes, parameters and payload schemas.
3. **Why mock repositories?** Unit tests isolate service behavior from external MySQL/Kafka.
4. **What is the Kafka workflow?** Registration in Student publishes an event, Marks consumes and persists it.
5. **What happens if Course fails?** A circuit breaker opens and returns an available=false fallback.
