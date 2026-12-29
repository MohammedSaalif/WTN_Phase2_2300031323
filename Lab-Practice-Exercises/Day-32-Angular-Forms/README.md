# Day 32: Angular Forms

**Concepts:** Template-driven forms, reactive forms, validation and real API registration.

## Exercises and implementation
1. TemplateFormComponent uses ngForm/ngModel and submits the registration form.
2. ReactiveFormComponent constructs a typed form group using FormBuilder.
3. Both enforce required, minlength, email, department pattern, minimum and maximum marks.
4. Conditional inline validation messages appear after a field is touched; invalid forms disable save.
5. Both submit to the same real Spring Boot/MySQL API. A success message shows the generated ID; failures are surfaced.

## How to run

### Backend (Spring Boot 4.2.1, Java 21, Maven, MySQL)
Run the database scripts in sequence using your own local MySQL account:
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
export DB_URL="jdbc:mysql://localhost:3306/studentdb_day32?allowPublicKeyRetrieval=true&useSSL=false"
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
Navigate between the template-driven and reactive forms; enter invalid data to trigger messages, then register distinct valid email addresses and check the API records.

## Output and screenshots
Actual Maven package succeeded for the standalone backend. Real MySQL 8.4.10 executed the schema and seed via offline initialization and emitted three expected rows (see database/verification.txt). Live MySQL socket startup was sandbox-denied: networked API/DB integration and Postman UI proof remain pending.
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

Maven package and real offline MySQL seed verification passed; live MySQL-backed HTTP CRUD and Postman graphical evidence remain blocked.

![Actual Chromium UI: 01-template-validation](screenshots/01-template-validation.png)

![Actual Chromium UI: 02-reactive-valid-form-no-submit](screenshots/02-reactive-valid-form-no-submit.png)

The screenshots demonstrate actual frontend behavior only (backend unavailable or form validation). They do not prove live MySQL operations.

<!-- angular-evidence-end -->

## Explain it in your own words
1. **How do template-driven forms work?** Angular directives derive the form model from the template.
2. **How do reactive forms differ?** The TypeScript class builds an explicit form model.
3. **Why mark inputs touched?** Avoid showing validation errors before the user interacts.
4. **What is Validators.pattern?** It checks an input against a regular expression.
5. **Why disable submit during saving?** It avoids duplicate requests while a registration is in progress.
