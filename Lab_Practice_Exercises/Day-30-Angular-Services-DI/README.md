# Day 30: Angular Services and Dependency Injection

**Concepts:** Injectable services and student CRUD in memory.

## Exercises and implementation
1. StudentService in `src/app/student.service.ts` uses @Injectable with root scope.
2. Student records and ID assignment are stored in the service, not the component.
3. StudentComponent receives the service via constructor dependency injection.
4. getStudents, getStudentById, addStudent, updateStudent and deleteStudent are implemented and called by the form/list.
5. The component uses service methods without instantiating its own service.

## How to run

Requires Node.js compatible with Angular 22, e.g. Node 24.24.0, and npm. Angular CLI and build tools are local dependencies.
```bash
npm install
npm exec -- ng version
npm run build
npm test
npm start
```
Open http://localhost:4200.

## Screens and expected behavior
Add a student, click Edit, save changes, then delete. This day intentionally uses an in-memory service; the next day changes to real MySQL through REST.

## Output and screenshots
Actual Node-only service logic test: all five required CRUD methods passed; Angular browser test is separate.
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

Node-only StudentService CRUD logic test passed; run `npm test` to reproduce.

![Actual Chromium UI: 01-updated-student](screenshots/01-updated-student.png)

![Actual Chromium UI: 02-deleted-student](screenshots/02-deleted-student.png)

<!-- angular-evidence-end -->

## Explain it in your own words
1. **What is a service?** A reusable class holding shared logic or data.
2. **Why dependency injection?** Angular provides dependencies, making them easier to substitute and test.
3. **What means providedIn root?** A root-level singleton provider is registered.
4. **Why return copies?** Components cannot accidentally mutate the service array or original records.
5. **Why is data reset after reload?** This lab uses an in-memory store rather than persistence.
