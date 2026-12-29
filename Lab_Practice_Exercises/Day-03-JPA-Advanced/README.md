# Day 03 – Spring Data JPA Advanced Operations

## Concepts
Java 21, Spring Boot 4.2.1, Spring MVC, Spring Data JPA, MySQL 8.4.

## Exercises
- Exercise 1: StudentService.page() validates page, size and sort; controller returns page metadata and content.
- Exercise 2: Student, Address, Department and Course entities use @OneToOne, @ManyToOne/@OneToMany, and @ManyToMany mapped with join table. StudentRequest links existing department/course IDs.
- Exercise 3: StudentRepository.qualifiedStudents() uses custom JPQL department and marks predicates.

## Setup and run
Start an actual MySQL Server. Create/import the schema with a local database account that has schema and data permissions.
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
mysql -u root -p < database/verify.sql
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
# Optional: export DB_URL='jdbc:mysql://localhost:3306/studentdb_advanced?allowPublicKeyRetrieval=true&useSSL=false'
mvn clean test package
java -jar target/day03-jpa-advanced-1.0.0.jar
```
Default port 8080. SERVER_PORT overrides it. `.env.example` documents variables but shell exports must be set. Use only a local database or a secure JDBC setup for remote hosts. This project is independent and does not modify any previous day.

## Endpoints
- GET /students — list students with page metadata
- POST /students — creates student; HTTP 201
- GET /students/{id} — returns student (200) or missing (404)
- PUT /students/{id} — updates student (200)
- DELETE /students/{id} — deletes student (200)
- GET /students?page=0&size=2&sortBy=studentName
- GET /students?page=0&size=2&sortBy=marks&descending=true
- GET /students/department?department=CSE
- GET /students/qualified?department=CSE&min=80
- GET /students/departments; GET /students/courses

Example POST JSON:
```json
{"studentName":"Saanvi Demo","email":"saanvi.demo@example.test","marks":88.5,"departmentId":1,"city":"Vijayawada","locality":"Patamata","courseIds":[1,2]}
```
Use the generated student ID returned in the response for subsequent requests. Day 03 returns linked department, address and course records.




## Verification
Import `postman/collection.json` into real Postman Desktop and run it in order. The collection uses a new email and its generated student ID, then deletes that record. Newman CLI can run the identical collection. Genuine graphical Postman evidence is not yet supplied; save screenshots under `screenshots/` after using real Postman UI. The [actual MySQL data verification](evidence/mysql-verification.md) records the offline seed and relationship verification with MySQL 8.4.10. Networked MySQL startup was blocked in this environment; Spring API integration and real Postman UI screenshots remain pending. All five projects compiled and packaged using Maven and JDK 21 (BUILD SUCCESS, tests skipped in that package build). See [build proof](evidence/maven-build.txt).

## Explain it in your own words
1. **What is PageRequest?** It defines zero-based page, size and sort.
2. **What is the owning side of Department–Student?** Student owns the department join column.
3. **What is the owning side of Student–Address?** Student owns the unique address join column.
4. **How is Many-to-Many mapped?** A join table stores student IDs and course IDs.
5. **How does JPQL differ from SQL?** JPQL queries entity properties; Hibernate generates SQL.
