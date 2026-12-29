# Day 06 – API Documentation using OpenAPI

## Concepts
Java 21, Spring Boot 4.2.1, Spring MVC, Spring Data JPA, MySQL 8.4 and Bean Validation, springdoc OpenAPI 3.3.1.

## Exercises
- Exercise 1: Springdoc OpenAPI starter + OpenApiConfiguration with title and version.
- Exercise 2: All CRUD operations annotated with @Operation, @ApiResponses.
- Exercise 3: @Parameter on ID/filter parameters and @Schema on model; validation responses documented.
- Exercise 4: /swagger-ui/index.html is the genuine UI; /v3/api-docs returns the live spec. UI screenshots remain pending; CLI API tests not claimed as GUI evidence.

## Setup and run
Start an actual MySQL Server. Create/import the schema with a local database account that has schema and data permissions.
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
mysql -u root -p < database/verify.sql
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
# Optional: export DB_URL='jdbc:mysql://localhost:3306/studentdb_docs?allowPublicKeyRetrieval=true&useSSL=false'
mvn clean test package
java -jar target/day06-openapi-1.0.0.jar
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
Open Swagger UI at http://localhost:8080/swagger-ui/index.html and OpenAPI JSON at http://localhost:8080/v3/api-docs.

## Verification
Import `postman/collection.json` into real Postman Desktop and run it in order. The collection uses a new email and its generated student ID, then deletes that record. Newman CLI can run the identical collection. Genuine graphical Postman evidence is not yet supplied; save screenshots under `screenshots/` after using real Postman UI. The [actual MySQL data verification](evidence/mysql-verification.md) records the offline seed and relationship verification with MySQL 8.4.10. Networked MySQL startup was blocked in this environment; Spring API integration and real Postman UI screenshots remain pending. All five projects compiled and packaged using Maven and JDK 21 (BUILD SUCCESS, tests skipped in that package build). See [build proof](evidence/maven-build.txt).

## Explain it in your own words
1. **What is OpenAPI?** A machine-readable REST API contract.
2. **What is Swagger UI?** A browser interface generated from the OpenAPI document that can call APIs.
3. **Why use @Operation?** It describes the purpose of an endpoint.
4. **Why use @ApiResponse?** It declares status codes and what they mean.
5. **Where is the JSON spec?** GET /v3/api-docs returns the generated OpenAPI contract.
