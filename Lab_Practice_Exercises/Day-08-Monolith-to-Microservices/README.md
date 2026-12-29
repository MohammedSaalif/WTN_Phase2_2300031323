# Day-08 — Independent Spring Boot Student, Course, Marks APIs, separate MySQL schemas.

## Exercises and implementation
Independent Spring Boot Student, Course, Marks APIs, separate MySQL schemas.
Each project has its own pom.xml; model records, JDBC repositories, service and REST controllers are under `src/<service>/src/main/java/com/saalif/wtn/`. Services persist independently; no shared database tables across services.




## Run
Ports: Student 8081, Course 8082, Marks 8083. Boot 4.2.1, Java 21. 

1. Install/start MySQL 8.x (port 3306) with a user authorized to create isolated schemas for this exercise; export `DB_USERNAME` and `DB_PASSWORD` before launch.
2. From this folder, run `mysql -u "$DB_USERNAME" -p < database/schema.sql`, then `mysql -u "$DB_USERNAME" -p < database/data.sql`. Password is prompted securely. Optional DB_HOST and DB_PORT environment variables override localhost:3306.
3. Run `mvn clean package` (JDK21, Maven 3.9.x). For each line below start a separate terminal with the same database environment variables.
```bash
java -jar src/course-service/target/course-service-1.0.0.jar
java -jar src/marks-service/target/marks-service-1.0.0.jar
java -jar src/student-service/target/student-service-1.0.0.jar
```
Start Eureka first (where present), then Course/Marks/Student, and Gateway last. Wait for registry to show service names. Run only one lab at a time to avoid port conflicts. No database passwords are committed.
## API examples
- Student: `GET http://localhost:8081/students`, `POST http://localhost:8081/students` with `{"studentName": "Nila Sen", "department": "CSE", "email": "nila@example.edu", "marks": 82.5}`; `GET/PUT/DELETE http://localhost:8081/students/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.
- Course: `GET http://localhost:8082/courses`, `POST http://localhost:8082/courses` with `{"courseName": "Operating Systems", "credits": 4}`; `GET/PUT/DELETE http://localhost:8082/courses/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.
- Mark: `GET http://localhost:8083/marks`, `POST http://localhost:8083/marks` with `{"studentId": 1, "courseId": 1, "marks": 89.0}`; `GET/PUT/DELETE http://localhost:8083/marks/{id}`. POST returns HTTP 201 and assigned ID, missing ID returns 404.

Import [Postman collection](postman/collection.json) for automated repeatable CRUD and the special endpoints above. Base URLs and request bodies are real; the returned IDs are saved as collection variables.
## Output and screenshots
Actual verification is reported in [verification/](verification/). **Actual offline MySQL 8.4.10 SQL execution passed:** all three isolated schemas and seed tables created and counted; see [offline SQL results](verification/mysql-offline-results.txt). All three independent Maven projects also packaged successfully; see [Maven build](verification/build.txt). All three real Spring Boot processes started and answered HTTP 404 at the unmapped root paths on ports 8081/8082/8083; see [startup check](verification/startup-check.txt). These are startup checks, not database CRUD API results. **MySQL runtime is currently blocked in the cloud:** the official MySQL 8.4.10 server initialized, but the managed environment rejected Unix socket creation (Operation not permitted). Even the authorized local-only retry was denied. No H2 or in-memory substitute was used. Run the database/API procedures on a machine supporting local MySQL. Offline SQL output is genuine and linked above. No MySQL-backed Java API execution is claimed until a real database listener is available.
Postman graphical screenshots are **pending**; collection JSON is provided separately. Do not substitute CLI output for mandatory screenshots.
Capture, after local execution, real Postman GET/POST/PUT/DELETE for Student, Course and Marks. Include MySQL schema/table output.

## Viva: explain it in your own words
1. **Why three projects?** They can be built and deployed independently.
2. **Why separate schemas?** Each service owns its data and cannot couple to another service table.
3. **How is an ID assigned?** The AUTO_INCREMENT primary key and GeneratedKeyHolder retrieve it.
4. **What is JdbcTemplate?** Spring helper that runs SQL and maps rows; it closes resources and translates SQL errors.
5. **What is the success status of DELETE?** 204 No Content; a missing record gives 404.
