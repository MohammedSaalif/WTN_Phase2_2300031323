# Day-10 — Spring Cloud Gateway routing to registered services, direct vs gateway access.

## Exercises and implementation
Spring Cloud Gateway routing to registered services, direct vs gateway access.
Each project has its own pom.xml; model records, JDBC repositories, service and REST controllers are under `src/<service>/src/main/java/com/saalif/wtn/`. Services persist independently; no shared database tables across services.
Discovery server and Feign client are included. Spring Cloud 2026.0.1 is the version selected by start.spring.io for Boot 4.2.1.
Gateway maps /api/students, /api/courses and /api/marks to discovery names using StripPrefix=1.


## Run
Ports: Student 8081, Course 8082, Marks 8083, Eureka 8761, Gateway 8080. Boot 4.2.1, Java 21. 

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

Import [Postman collection](postman/collection.json) for automated repeatable CRUD and the special endpoints above. Base URLs and request bodies are real; the returned IDs are saved as collection variables.
## Output and screenshots
Actual verification is reported in [verification/](verification/). **Actual offline MySQL 8.4.10 SQL execution passed:** all three isolated schemas and seed tables created and counted; see [offline SQL results](verification/mysql-offline-results.txt). **MySQL runtime is currently blocked in the cloud:** the official MySQL 8.4.10 server initialized, but the managed environment rejected Unix socket creation (Operation not permitted). Even the authorized local-only retry was denied. No H2 or in-memory substitute was used. Run the database/API procedures on a machine supporting local MySQL. Offline SQL output is genuine and linked above. **All Maven reactor modules packaged successfully**, see [build log](verification/build.txt). No MySQL-backed Java API execution is claimed until a real database listener is available.
Postman graphical screenshots are **pending**; collection JSON is provided separately. Do not substitute CLI output for mandatory screenshots.
Capture, after local execution, real Postman GET/POST/PUT/DELETE for Student, Course and Marks. Include MySQL schema/table output. Also capture actual Eureka dashboard listing all three services and Feign call. Capture gateway and direct calls.

## Viva: explain it in your own words
1. **What is a gateway?** A central client-facing router to internal services.
2. **What does lb:// mean?** Resolve a logical service name through Spring Cloud LoadBalancer.
3. **What is StripPrefix=1?** Removes /api before forwarding the backend path.
4. **Does the gateway store student data?** No; it forwards requests to the service that owns the schema.
5. **Why keep direct vs gateway tests?** Comparing results proves routing, not just backend availability.
