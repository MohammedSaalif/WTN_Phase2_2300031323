# Day 33: Angular Material and Angular Evaluation

**Concepts:** Angular Material dashboard, sort, pagination, search, dialogs and real CRUD APIs.

## Exercises and implementation
1. Angular Material and Angular CDK are declared in package.json.
2. DashboardComponent imports MatToolbarModule, MatSidenavModule, MatTableModule, MatPaginatorModule, MatSortModule, MatFormFieldModule, MatInputModule, MatButtonModule and MatDialogModule.
3. The dashboard lists students with search, sortable columns and paginator.
4. It fetches data from the REST API, retrieves one student before editing, creates/updates via a Material dialog and deletes only after confirmation.
5. Errors and success messages are visible; a separate Spring Boot/MySQL backend and database scripts make this day standalone.

## How to run

### Backend (Spring Boot 4.2.1, Java 21, Maven, MySQL)
Run the database scripts in sequence using your own local MySQL account:
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/data.sql
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
export DB_URL="jdbc:mysql://localhost:3306/studentdb_day33?allowPublicKeyRetrieval=true&useSSL=false"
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
With the backend running, filter by department/name, sort by marks, add a student through the dialog, edit and delete it. The table should reflect real API changes.

## Output and screenshots
Actual Maven package succeeded for the standalone backend. Real MySQL 8.4.10 executed the schema and seed via offline initialization and emitted three expected rows (see database/verification.txt). Live MySQL socket startup was sandbox-denied: networked API/DB integration and Postman UI proof remain pending.
See the actual checks below. Postman UI verification remains pending where applicable; no screenshots are fabricated.




<!-- angular-evidence-start -->

### Verification evidence

Actual Angular production build passed (Angular 22.3.4, Node 24.24.0). [Build evidence](verification.txt).

Actual sandboxed Chromium/Playwright localhost browser test passed. [Execution details](verification.txt).

Maven package and real offline MySQL seed verification passed; live MySQL-backed HTTP CRUD and Postman graphical evidence remain blocked.

![Actual Chromium UI: 01-material-dashboard-backend-unavailable](screenshots/01-material-dashboard-backend-unavailable.png)

![Actual Chromium UI: 02-add-dialog-validation](screenshots/02-add-dialog-validation.png)

The screenshots demonstrate actual frontend behavior only (backend unavailable or form validation). They do not prove live MySQL operations.

<!-- angular-evidence-end -->

## Explain it in your own words
1. **What is MatTableDataSource?** A Material table data source with local filtering, sorting and pagination.
2. **How does MatPaginator connect?** Assign its instance to the table data source after view initialization.
3. **What is MatDialog?** It opens a component in an overlay and returns a result after closing.
4. **Why fetch by ID before editing?** It refreshes the record with the latest persisted data.
5. **How are API failures handled?** The Observable error callback sets a visible error message.
