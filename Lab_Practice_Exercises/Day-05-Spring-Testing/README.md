# Day 05 – Spring Testing and Mocking

## Concepts
Java 21, Spring Boot 4.2.1, Spring MVC, Spring Data JPA, MySQL 8.4 and Bean Validation, JUnit, Mockito and MockMvc.

## Exercises
- Exercises 1–3: StudentServiceTest includes JUnit and Mockito creation, retrieval, missing student, deletion, duplicate and invalid marks tests.
- Exercise 4: StudentApiIntegrationTest uses @SpringBootTest + @AutoConfigureMockMvc against real MySQL; GET, POST, PUT, DELETE, 404 and invalid request checks.

## Setup and run
Start an actual MySQL Server. Create/import the schema with a local database account that has schema and data permissions.
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
mysql -u root -p < database/verify.sql
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
# Optional: export DB_URL='jdbc:mysql://localhost:3306/studentdb_testing?allowPublicKeyRetrieval=true&useSSL=false'
mvn clean test package
java -jar target/day05-spring-testing-1.0.0.jar
```
Default port 8080. SERVER_PORT overrides it. `.env.example` documents variables but shell exports must be set. Use only a local database or a secure JDBC setup for remote hosts. This project is independent and does not modify any previous day.

## Endpoints
- GET /students — list students
- POST /students — creates student; HTTP 201
- GET /students/{id} — returns student (200) or missing (404)
- PUT /students/{id} — updates student (200)
- DELETE /students/{id} — deletes student (200)
- GET /students/department?department=CSE
- GET /students/name?name=Nikhil%20Rao
- GET /students/marks?min=80

Example POST JSON:
```json
{"studentName":"Saanvi Demo","department":"CSE","email":"saanvi.demo@example.test","marks":88.5}
```
Use the generated student ID returned in the response for subsequent requests. Day 03 returns linked department, address and course records.

Validation errors are HTTP 400 with an errors map. Duplicate email returns HTTP 409.


## Verification
Import `postman/collection.json` into real Postman Desktop and run it in order. The collection uses a new email and its generated student ID, then deletes that record. Newman CLI can run the identical collection. Genuine graphical Postman evidence is not yet supplied; save screenshots under `screenshots/` after using real Postman UI. The [actual MySQL data verification](evidence/mysql-verification.md) records the offline seed and relationship verification with MySQL 8.4.10. Networked MySQL startup was blocked in this environment; Spring API integration and real Postman UI screenshots remain pending. All five projects compiled and packaged using Maven and JDK 21 (BUILD SUCCESS, tests skipped in that package build). See [build proof](evidence/maven-build.txt). The six `StudentServiceTest` JUnit/Mockito unit cases (create, retrieve, missing ID, delete, duplicate email and invalid marks) all passed, 0 failures/errors. Run just these with `mvn -Dtest=StudentServiceTest test`. [Unit test proof](evidence/junit-unit-summary.txt). Full `StudentApiIntegrationTest` compiled successfully but requires a running MySQL database; not executed in this environment.

## Explain it in your own words
1. **What is Mockito?** A Java mocking library that substitutes dependencies for focused tests.
2. **How do @Mock and @InjectMocks differ?** @Mock creates mock dependencies; @InjectMocks injects them into the subject.
3. **What does when().thenReturn() do?** It stubs a dependency response.
4. **What is verify()?** It checks that a particular dependency method was called.
5. **Why MockMvc with a real DB?** MockMvc drives Spring MVC requests through real routing and service/repository interactions while avoiding a network server.
