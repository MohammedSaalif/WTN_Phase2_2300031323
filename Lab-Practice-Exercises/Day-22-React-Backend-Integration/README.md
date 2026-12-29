# Day-22: ReactJS Evaluation and Backend Integration
**Concepts:** React, fetch, Spring Boot CRUD, loading and error handling

## Exercises
- **1.** App.jsx calls the actual Spring REST backend with fetch; vite.config.js proxies /api to port 8022.
- **2.** Student registration POST, list GET, update PUT and delete DELETE; search filters the currently fetched records by name, ID, department or email.
- **3.** Loading, busy, error and success states are shown; form validates required fields, email and marks.
- **4.** src/backend contains an independently runnable copy of the verified Day-01 Spring CRUD implementation, configured at 8022. Data remains in memory until restart (MySQL was not required for Day-22).

## Run
Node 24.15+ LTS (or Node 22.22.2+) and npm. In this folder:
```sh
npm install
npm run dev
```
Open http://localhost:5122. To validate independently:
```sh
npm run build
npm test
```
First start the Spring API from this day:
```sh
cd src/backend
mvn test package
java -jar target/day22-student-api-1.0.0.jar
```
In the Day-22 root run npm install, then npm run dev. API endpoints are GET/POST http://localhost:8022/students and GET/PUT/DELETE /students/{id}. A Postman collection is under `postman/`. Example POST body: `{"studentName":"Riya Naik","department":"CSE","email":"riya@example.edu","marks":78}`. The backend responds 201 with the generated studentId. The React test for genuine integration can be run after starting the real backend:
```sh
DAY22_LIVE=1 VITE_API_BASE=http://127.0.0.1:8022/students npm test
```
No mock API is used by the integration test.

## Expected screens and behavior
Register a student with CSE, valid email and 78 marks. Search by name. Edit marks to 91, then delete. A missing backend shows an error, and refreshing after restart restores seed data.

## Execution and screenshots
See `verification.txt` for the actual build/test output if present. The actual Chromium browser test output is saved in `browser-verification.txt`. Postman graphical UI screenshots, where required, remain pending; no such evidence is fabricated.

## Explain it in your own words
1. **What is an HTTP REST API?** An interface exchanging resource representations using HTTP methods.
2. **Why use fetch?** It is a built-in promise-based HTTP client.
3. **Why use a Vite proxy?** It routes the frontend request to the Spring server locally without cross-origin trouble.
4. **What is a loading state?** A value indicating an asynchronous operation is underway.
5. **Why refresh after CRUD?** It makes frontend state reflect the actual server data.

## Actual browser evidence
Generated directly from the tested running application using Chromium.

![01-browser-registration](screenshots/01-browser-registration.png)

![02-browser-update](screenshots/02-browser-update.png)

![03-browser-delete](screenshots/03-browser-delete.png)
