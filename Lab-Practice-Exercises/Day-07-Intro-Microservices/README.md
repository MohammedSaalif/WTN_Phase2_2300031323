# Day-07 — Introduction to Microservices

**Concepts:** monolithic modules, dependencies, modular boundaries. 
- Exercise 1: Four independently addressed REST controllers, records and shared ManagementService (src/main/java/com/saalif/wtn).
- Exercises 2–4: [Architecture and comparison](architecture.md).

## Run
JDK 21, Maven 3.9, Spring Boot 4.2.1. From this folder: `mvn clean package` and `java -jar target/day07-monolith-1.0.0.jar`; listens on 8080. Seed data is local in-memory and resets at restart.
| Method | Route | Purpose |
|---|---|---|
| GET, POST | /students | Student module |
| GET, POST | /courses | Course module |
| GET, POST | /marks | Marks module |
| GET, POST | /departments | Department module |
Sample: `curl http://localhost:8080/students`. On fresh start returns a student named Amina Rao linked to Computer Science. Unknown department/student/course in a create request gives HTTP 400. Postman: [collection](postman/collection.json).

## Output and screenshots
**Verified locally:** Maven BUILD SUCCESS; Newman 8 actual requests and 8 assertions, zero failures; additional HTTP dependency checks rejected invalid references with 400. See [Newman results](verification/newman-results.txt) and [dependency checks](verification/dependencies-check.txt). The initial test exposed omitted primitive IDs being rejected by Jackson; replacing generated-ID fields with nullable Long fixed all four POST requests.
Postman graphical screenshots are **pending**; collection JSON is provided separately. Do not substitute CLI output for mandatory screenshots.
Capture, after local execution, screenshots of each real GET and create request showing URL/method/status/body.

## Viva: explain it in your own words
1. **Why monolithic?** One deployable process and shared data.
2. **Why modules?** Separate responsibilities despite common deployment.
3. **What depends on department?** Student and Course.
4. **How are marks checked?** Verify both student and course and 0–100 range.
5. **Why microservices?** Independent deployments/scaling; trade-off is network failures and operational complexity.
