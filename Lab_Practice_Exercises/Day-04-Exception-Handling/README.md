# Day 04 – Exception Handling and REST API Validation

## Concepts
Java 21, Spring Boot 4.2.1, Spring MVC, Spring Data JPA, MySQL 8.4 and Bean Validation.

## Exercises
- Exercise 1: StudentNotFoundException, DuplicateStudentException and InvalidMarksException in exception package.
- Exercise 2: GlobalExceptionHandler uses @ControllerAdvice and @ExceptionHandler to return structured errors.
- Exercise 3: Student uses @NotBlank, @Email, @NotNull, @DecimalMin and @DecimalMax; controller validates POST/PUT with @Valid. Service also protects marks and duplicate email.

## Setup and run
Start an actual MySQL Server. Create/import the schema with a local database account that has schema and data permissions.
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
mysql -u root -p < database/verify.sql
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
# Optional: export DB_URL='jdbc:mysql://localhost:3306/studentdb_validation?allowPublicKeyRetrieval=true&useSSL=false'
mvn clean test package
java -jar target/day04-exception-handling-1.0.0.jar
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
Import `postman/collection.json` into real Postman Desktop and run it in order. The collection uses a new email and its generated student ID, then deletes that record. Newman CLI can run the identical collection. Genuine graphical Postman evidence is not yet supplied; save screenshots under `screenshots/` after using real Postman UI. The [actual MySQL data verification](evidence/mysql-verification.md) records the offline seed and relationship verification with MySQL 8.4.10. Networked MySQL startup was blocked in this environment; Spring API integration and real Postman UI screenshots remain pending. All five projects compiled and packaged using Maven and JDK 21 (BUILD SUCCESS, tests skipped in that package build). See [build proof](evidence/maven-build.txt). The supplementary `StudentValidationTest` standalone MockMvc + Mockito test successfully verified 4 cases: invalid request fields, missing ID 404, duplicate 409 and domain-level marks validation. [JUnit test proof](evidence/junit-mvc-summary.txt). It uses a mocked repository and is not claimed as real database integration.

## Explain it in your own words
1. **Why @Valid?** It triggers validation of the incoming request body before the controller method.
2. **HTTP 409 vs 400?** 409 indicates a conflicting resource; 400 indicates an invalid input.
3. **Why a global advice?** One place translates domain exceptions into consistent HTTP errors.
4. **Why unique email at both layers?** The service returns a clear error; the DB prevents duplicates even in concurrent writes.
5. **What is InvalidMarksException?** A domain-level exception thrown if marks are missing, non-finite or outside 0–100.
