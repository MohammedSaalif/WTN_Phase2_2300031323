# Day 31: Angular Routing and REST API Integration

**Concepts:** Routes, dynamic IDs, HttpClient and a real Spring Boot/JPA/MySQL backend.

## Exercises and implementation
1. The routes are /home, /students, /students/:id and /add-student.
2. AppComponent uses RouterLink and RouterOutlet.
3. StudentDetailComponent reads the id route parameter and retrieves it.
4. StudentService uses HttpClient for real GET/POST/PUT/DELETE REST calls via the Angular dev-server proxy.
5. A standalone Spring Boot backend in backend/ uses Spring Data JPA and MySQL; database/schema.sql and data.sql create and seed its independent schema.
6. List/detail/add components handle loading and errors; registration navigates to the newly created student.

## How to run

### Backend (Spring Boot 4.2.1, Java 21, Maven, MySQL)
Run the database scripts in sequence using your own local MySQL account:
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
export DB_URL="jdbc:mysql://localhost:3306/studentdb_day31?allowPublicKeyRetrieval=true&useSSL=false"
cd backend
mvn spring-boot:run
```
Ensure the database account has access to the specified schema. Backend defaults to port 8080. No credentials are stored in source. Every frontend HTTP request times out after 8 seconds so an unreachable backend does not leave the UI loading indefinitely. Angular 22 asynchronous success/error handlers explicitly mark the component for change detection so the result becomes visible; this fix was tested in actual Chromium.

### API
| Method | Path | Status |
| --- | --- | --- |
| GET | /api/students | 200 |
| GET | /api/students/{id} | 200 or 404 |
| POST | /api/students | 201 |
| PUT | /api/students/{id} | 200 or 404 |
| DELETE | /api/students/{id} | 200 or 404 |

Example POST JSON (use a unique email):
```json
{"studentName":"Sana Reddy","department":"CSE","email":"sana@example.test","marks":86}
```
Successful response includes generated studentId. Import `postman/collection.json` to execute the real API.

### Frontend (separate terminal in this day folder)
Requires Node.js compatible with Angular 22, e.g. Node 24.24.0, and npm. Angular CLI and build tools are local dependencies.
```bash
npm install
npm exec -- ng version
npm run build
npm start
```
Open http://localhost:4200.

## Screens and expected behavior
Start MySQL and API, then the Angular application. Navigate students, click a student name and register a new student. The browser should display live records from the backend.

## Output and screenshots
Actual Maven package succeeded for the standalone backend. Real MySQL 8.4.10 executed the schema and seed via offline initialization and emitted three expected rows (see database/verification.txt). Live MySQL socket startup was sandbox-denied: networked API/DB integration and Postman UI proof remain pending.
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

Maven package and real offline MySQL seed verification passed; live MySQL-backed HTTP CRUD and Postman graphical evidence remain blocked.

![Actual Chromium UI: 01-student-list-backend-unavailable](screenshots/01-student-list-backend-unavailable.png)

![Actual Chromium UI: 02-registration-route](screenshots/02-registration-route.png)

![Actual Chromium UI: 03-dynamic-id-backend-unavailable](screenshots/03-dynamic-id-backend-unavailable.png)

The screenshots demonstrate actual frontend behavior only (backend unavailable or form validation). They do not prove live MySQL operations.

<!-- angular-evidence-end -->

## Explain it in your own words
1. **What is RouterLink?** A directive that navigates within an Angular app.
2. **How to read dynamic params?** ActivatedRoute.paramMap provides a route parameter.
3. **What does HttpClient return?** An Observable of the response.
4. **Why use an Angular proxy?** It forwards /api requests to the backend without cross-origin requests from the browser.
5. **Which layer persists records?** Spring Data JPA maps the student entity into the MySQL table.
