# Day-09 — Discovery with Eureka and a Student → Course OpenFeign client using Spring Cloud LoadBalancer.

## Exercises and implementation
Discovery with Eureka and a Student → Course OpenFeign client using Spring Cloud LoadBalancer.
Each project has its own pom.xml; model records, JDBC repositories, service and REST controllers are under `src/<service>/src/main/java/com/saalif/wtn/`. Services persist independently; no shared database tables across services.
Discovery server and Feign client are included. Spring Cloud 2026.0.1 is the version selected by start.spring.io for Boot 4.2.1.



## Run
Ports: Student 8081, Course 8082, Marks 8083, Eureka 8761. Boot 4.2.1, Java 21. 

1. Install/start MySQL 8.x (port 3306) with a user authorized to create isolated schemas for this exercise; export `DB_USERNAME` and `DB_PASSWORD` before launch.
2. From this folder, run `mysql -u "$DB_USERNAME" -p < database/schema.sql`, then `mysql -u "$DB_USERNAME" -p < database/data.sql`. Password is prompted securely. Optional DB_HOST and DB_PORT environment variables override localhost:3306.
3. Run `mvn clean package` (JDK21, Maven 3.9.x). For each line below start a separate terminal with the same database environment variables.
```bash
java -jar src/eureka-server/target/eureka-server-1.0.0.jar
java -jar src/course-service/target/course-service-1.0.0.jar
java -jar src/marks-service/target/marks-service-1.0.0.jar
java -jar src/student-service/target/student-service-1.0.0.jar
```
Start Eureka first (where present), then Course/Marks/Student, and Gateway last. Wait for registry to show service names. Run only one lab at a time to avoid port conflicts. No database passwords are committed.
## API examples
- Student: `GET http://localhost:8081/students`, `POST http://localhost:8081/students` with `{"studentName": "Nila Sen", "department": "CSE", "email": "nila@example.edu", "marks": 82.5}`; `GET/PUT/DELETE http://localhost:8081/students/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.
- Course: `GET http://localhost:8082/courses`, `POST http://localhost:8082/courses` with `{"courseName": "Operating Systems", "credits": 4}`; `GET/PUT/DELETE http://localhost:8082/courses/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.
- Mark: `GET http://localhost:8083/marks`, `POST http://localhost:8083/marks` with `{"studentId": 1, "courseId": 1, "marks": 89.0}`; `GET/PUT/DELETE http://localhost:8083/marks/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.
- Open Eureka dashboard at `http://localhost:8761`. `curl -H "Accept: application/json" http://localhost:8761/eureka/apps` lists registered applications. Wait for discovery before Feign calls.

Import [Postman collection](postman/collection.json) for automated repeatable CRUD and the special endpoints above. Base URLs and request bodies are real; the returned IDs are saved as collection variables.
## Output and screenshots
Actual verification is reported in [verification/](verification/). **Actual offline MySQL 8.4.10 SQL execution passed:** all three isolated schemas and seed tables created and counted; see [offline SQL results](verification/mysql-offline-results.txt). **MySQL runtime is currently blocked in the cloud:** the official MySQL 8.4.10 server initialized, but the managed environment rejected Unix socket creation (Operation not permitted). Even the authorized local-only retry was denied. No H2 or in-memory substitute was used. Run the database/API procedures on a machine supporting local MySQL. Offline SQL output is genuine and linked above. **All Maven reactor modules packaged successfully**, see [build log](verification/build.txt). **Real Eureka runtime passed:** all three named services registered UP on their exact ports; dashboard HTML included each. See [discovery check](verification/discovery-results.txt), [registry JSON](verification/eureka-registry.json), and [actual dashboard export](verification/eureka-dashboard.html). UI screenshot still pending. No MySQL-backed Java API execution is claimed until a real database listener is available.
Postman graphical screenshots are **pending**; collection JSON is provided separately. Do not substitute CLI output for mandatory screenshots.
Capture, after local execution, real Postman GET/POST/PUT/DELETE for Student, Course and Marks. Include MySQL schema/table output. Also capture actual Eureka dashboard listing all three services and Feign call.

## Viva: explain it in your own words
1. **Why Eureka?** A registry lets clients locate live service instances by name.
2. **How do services register?** The Eureka client sends heartbeat/registration; the server tracks instances.
3. **What is OpenFeign?** A declarative HTTP client built from an annotated Java interface.
4. **What does LoadBalancer do?** Selects a service instance from discovery for an outgoing request.
5. **Where is the discovery dashboard?** Port 8761; it reports the Student, Marks and Course registrations.
