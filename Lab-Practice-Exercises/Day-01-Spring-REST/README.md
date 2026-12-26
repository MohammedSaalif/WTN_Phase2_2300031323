# Day 01: Spring REST API Fundamentals

- **Day:** Day-01-Spring-REST
- **Concepts:** Spring REST, HTTP methods (`GET`, `POST`, `PUT`, `DELETE`), REST architecture, status codes, layered design
- **Tech Stack:** Java 21 (Temurin 21.0.3), Spring Boot 4.2.1, Maven 3.9.11
- **Package:** `com.saalif.wtn`

## Exercises

| Exercise | What was done | Files |
|---|---|---|
| **Exercise 1:** Spring Boot Student Management REST API | Built a standalone Spring Boot app on port `8080` with `Student` (`studentId`, `studentName`, `department`, `email`, `marks`), layered into model, in-memory repository, service, controller, and exception handler. Implemented all 5 CRUD endpoints. | [pom.xml](pom.xml), [Day01StudentRestApplication.java](src/main/java/com/saalif/wtn/Day01StudentRestApplication.java), [Student.java](src/main/java/com/saalif/wtn/model/Student.java), [StudentRepository.java](src/main/java/com/saalif/wtn/repository/StudentRepository.java), [StudentService.java](src/main/java/com/saalif/wtn/service/StudentService.java), [StudentController.java](src/main/java/com/saalif/wtn/controller/StudentController.java), [StudentNotFoundException.java](src/main/java/com/saalif/wtn/exception/StudentNotFoundException.java), [GlobalExceptionHandler.java](src/main/java/com/saalif/wtn/exception/GlobalExceptionHandler.java) |
| **Exercise 2:** Test all endpoints using Postman | Exported a Postman v2.1 collection covering all 5 CRUD endpoints plus a missing-ID `404` check, and verified every endpoint against the live running server with `curl`. Running inside the Postman UI and saving screenshots are pending manual steps. | [postman/collection.json](postman/collection.json) |

> **Note:** Day 01 stores records in an in-memory `LinkedHashMap` inside `StudentRepository`, pre-seeded with 4 sample students. MySQL + Spring Data JPA persistence begins in Day 02.

## How to Run

No environment variables or database are required for Day 01.

- **Port:** `8080`
- **Build & test:**
  ```bash
  cd Lab-Practice-Exercises/Day-01-Spring-REST
  mvn test package
  ```
- **Run (using JDK 21 on macOS if another JDK is default):**
  ```bash
  JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-21.0.3+9/Contents/Home mvn spring-boot:run
  ```
  Or run the packaged JAR:
  ```bash
  JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-21.0.3+9/Contents/Home \
    java -jar target/day01-spring-rest-1.0.0.jar
  ```

## REST Endpoints

| Method | Path | Status Codes | Description |
|---|---|---|---|
| `GET` | `/students` | `200 OK` | List all students |
| `GET` | `/students/{id}` | `200 OK`, `404 Not Found` | Retrieve one student by ID |
| `POST` | `/students` | `201 Created` | Add a new student (server assigns `studentId`) |
| `PUT` | `/students/{id}` | `200 OK`, `404 Not Found` | Update an existing student |
| `DELETE` | `/students/{id}` | `200 OK`, `404 Not Found` | Delete a student by ID |

### Sample Request & Verified Response (`POST /students`)

Request:
```json
{
  "studentName": "Rohan Deshmukh",
  "department": "MECH",
  "email": "rohan.deshmukh@example.edu",
  "marks": 85.0
}
```

Response (`201 Created`):
```json
{
  "studentId": 5,
  "studentName": "Rohan Deshmukh",
  "department": "MECH",
  "email": "rohan.deshmukh@example.edu",
  "marks": 85.0
}
```

### Sample Error Response (`GET /students/999` → `404 Not Found`)
```json
{
  "timestamp": "2026-12-26T10:24:42.134593Z",
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with id: 999"
}
```

## Output and Screenshots

### Verified Live Test Output (`curl` against `http://localhost:8080`)
- `mvn test package`: `Tests run: 1, Failures: 0, Errors: 0, Skipped: 0` (`BUILD SUCCESS`).
- `GET /students` → `HTTP/1.1 200` (returned 4 seeded records: IDs 1–4).
- `POST /students` → `HTTP/1.1 201` (created student ID `5`, Rohan Deshmukh).
- `GET /students/5` → `HTTP/1.1 200` (returned student ID `5`).
- `PUT /students/5` → `HTTP/1.1 200` (updated department to `CSE`, marks to `92.5`).
- `DELETE /students/5` → `HTTP/1.1 200` (`{"message":"Student deleted successfully","studentId":5}`).
- `GET /students/999` → `HTTP/1.1 404` (`Student not found with id: 999`).
- `GET /students/5` (after delete) → `HTTP/1.1 404` (`Student not found with id: 5`).

### Screenshots (Manual Action Required)
No screenshots have been captured yet because Postman is not installed on this machine. After installing Postman, import [postman/collection.json](postman/collection.json), run each request against `http://localhost:8080`, and save screenshots into `screenshots/` (for example `get-all.png`, `post-create.png`, `put-update.png`, `delete-student.png`, `get-404.png`).

## Explain It in Your Own Words (Viva Q&A)

1. **Why use `@RestController` instead of `@Controller`?**
   `@RestController` combines `@Controller` and `@ResponseBody`. It tells Spring to serialize the returned Java object directly as JSON in the HTTP response body instead of looking up an HTML view template.
2. **Why did we split code into controller, service, and repository classes even without a database?**
   Each layer has one clear responsibility: `StudentController` handles HTTP routing and status codes, `StudentService` holds business rules (such as throwing `StudentNotFoundException` when an ID is missing), and `StudentRepository` manages data storage. When we switch to MySQL + JPA in Day 02, only the repository layer needs to change significantly.
3. **What is the difference between `@PathVariable` and `@RequestBody`?**
   `@PathVariable` reads a value from the URL path itself (like `5` in `/students/5`), while `@RequestBody` parses the JSON payload sent inside a `POST` or `PUT` request into a `Student` object.
4. **Why does `POST /students` return `201 Created` and a missing ID return `404 Not Found`?**
   Proper HTTP status codes communicate the outcome clearly to clients without parsing the message text: `201` indicates a new resource was created, `200` indicates success for read/update/delete, and `404` indicates the requested student ID does not exist.
5. **What does `GlobalExceptionHandler` with `@RestControllerAdvice` do?**
   It catches exceptions thrown anywhere in the controllers (here `StudentNotFoundException`) in one central place and converts them into a consistent JSON error response with the right HTTP status code.
