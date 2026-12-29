# Day 02 – Spring Data JPA and Database Connectivity

## Concepts
Java 21, Spring Boot 4.2.1, Spring MVC, Spring Data JPA, MySQL 8.4.

## Exercises
- Exercise 1: Student entity, MySQL studentdb, environment-configured application.properties, JpaRepository and StudentService CRUD.
- Exercise 2: Derived findByDepartment, findByStudentName, findByMarksGreaterThan in StudentRepository and filter endpoints.
- Exercise 3: database/schema.sql, data.sql and direct MySQL SELECT verification.

## Setup and run
Start an actual MySQL Server. Create/import the schema with a local database account that has schema and data permissions.
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
mysql -u root -p < database/verify.sql
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
# Optional: export DB_URL='jdbc:mysql://localhost:3306/studentdb?allowPublicKeyRetrieval=true&useSSL=false'
mvn clean test package
java -jar target/day02-spring-data-jpa-1.0.0.jar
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




## Verification
Import `postman/collection.json` into real Postman Desktop and run it in order. The collection uses a new email and its generated student ID, then deletes that record. Newman CLI can run the identical collection. Genuine graphical Postman evidence is not yet supplied; save screenshots under `screenshots/` after using real Postman UI. The [actual MySQL data verification](evidence/mysql-verification.md) records the offline seed and relationship verification with MySQL 8.4.10. Networked MySQL startup was blocked in this environment; Spring API integration and real Postman UI screenshots remain pending. All five projects compiled and packaged using Maven and JDK 21 (BUILD SUCCESS, tests skipped in that package build). See [build proof](evidence/maven-build.txt).

## Explain it in your own words
1. **What is JPA?** Java Persistence API specifies mapping Java entities to relational tables; Hibernate is an implementation.
2. **Why JpaRepository?** It provides CRUD methods without handwritten SQL.
3. **How do finder names work?** Spring Data derives query predicates from property names and keywords.
4. **Why use IDENTITY?** MySQL auto-increment generates the primary key.
5. **How check persistence?** Query the same MySQL database after API writes, then restart the app.
