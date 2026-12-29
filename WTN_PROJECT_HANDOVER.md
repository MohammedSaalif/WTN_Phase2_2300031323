# Wipro TalentNext Phase 2 — Project handover and recovery manual

**Mohammed Saalif Udyawar · 2300031323 · Batch 1**  
**Prepared:** 30 December 2026 (IST)  
**Repository:** [MohammedSaalif/WTN-FullStack-Practice](https://github.com/MohammedSaalif/WTN-FullStack-Practice) (private; maintain authorized access)

## 1. What was delivered

- 32 standalone lab exercises, Days 01–33 excluding Day 23 (not in the supplied exercise list).
- EstateBridge, an original educational real-estate platform with React frontend, seven Spring Boot business services, Eureka discovery and API Gateway, MySQL and Kafka.
- Explanatory READMEs and viva questions; source code, Maven POMs, npm manifests/lockfiles, SQL setup and seeds, Postman collections, architecture/API/event/database documentation, actual build/test output and genuine browser screenshots.
- All 32 lab build checks and nine capstone backend application package checks passed during initial development. The later local execution on my Mac added actual Postman UI, Newman, MySQL, Kafka and capstone browser evidence.
- The work uses original packages, fictional educational data, and explicit verification scope.

**Important:** This handover accompanies the final reviewed Git commit. Exact lab and capstone totals match `VERIFICATION_STATUS.md` and the checked-in logs. GUI screenshots and CLI results are distinct forms of evidence.

## 2. Lab-by-lab guide

| Lab (click its README) | Implementation | Local ports / DB | Execution evidence |
|---|---|---|---|
| [Day-01-Spring-REST ](Lab_Practice_Exercises/Day-01-Spring-REST/README.md) | Student CRUD with in-memory repository, REST controller, generated IDs and 404 handling. | 8080 (no DB) | Postman UI 7 requests / 15 assertions passed; earlier Newman 14/30. |
| [Day-02-Spring-Data-JPA ](Lab_Practice_Exercises/Day-02-Spring-Data-JPA/README.md) | Spring Data JPA, MySQL CRUD, derived department/name/marks queries. | 8080; studentdb | Postman UI 10 requests / 18 assertions passed. |
| [Day-03-JPA-Advanced ](Lab_Practice_Exercises/Day-03-JPA-Advanced/README.md) | Pagination, sorting, JPA relationships and custom JPQL. | 8080; studentdb_advanced | Postman UI 12 requests / 21 assertions passed. |
| [Day-04-Exception-Handling ](Lab_Practice_Exercises/Day-04-Exception-Handling/README.md) | Global exception handling, field validation, missing ID, duplicate email and invalid marks. | 8080; studentdb_validation | Postman UI 12 requests / 22 assertions passed; expected HTTP 400, 409, 404. |
| [Day-05-Spring-Testing ](Lab_Practice_Exercises/Day-05-Spring-Testing/README.md) | JUnit, Mockito and actual MySQL MockMvc integration tests. | 8080; studentdb_testing | 10 Maven tests passed (4 integration + 6 unit); live Newman 12 requests / 22 assertions passed. |
| [Day-06-OpenAPI ](Lab_Practice_Exercises/Day-06-OpenAPI/README.md) | Springdoc OpenAPI annotations, API specification and Swagger UI. | 8080; studentdb_docs | Live Newman 13 requests / 24 assertions passed; OpenAPI JSON and Swagger screenshot reported. |
| [Day-07-Intro-Microservices ](Lab_Practice_Exercises/Day-07-Intro-Microservices/README.md) | Student, Course, Marks, Department monolith and architecture comparison. | 8080 (in-memory) | 8 actual Newman requests / 8 assertions passed; invalid references rejected. |
| [Day-08-Monolith-to-Microservices ](Lab_Practice_Exercises/Day-08-Monolith-to-Microservices/README.md) | Split Student, Course and Marks into independent services and schemas. | 8081–8083 | Live Newman 18 requests / 21 assertions passed. |
| [Day-09-Spring-Cloud-Eureka-Feign ](Lab_Practice_Exercises/Day-09-Spring-Cloud-Eureka-Feign/README.md) | Eureka registration and Feign service-to-service calls. | 8761, 8081–8083 | Live Newman 20 requests / 23 assertions passed; Eureka screenshot reported. |
| [Day-10-API-Gateway ](Lab_Practice_Exercises/Day-10-API-Gateway/README.md) | Gateway routes /api/students, /api/courses and /api/marks to discovery names. | 8761, 8080–8083 | Live Newman 23 requests / 26 assertions passed. |
| [Day-11-Resilience4J ](Lab_Practice_Exercises/Day-11-Resilience4J/README.md) | Resilience4J fallback and circuit breaker state transitions. | 8761, 8080–8083 | Live Newman 24 requests / 27 assertions passed; CLOSED → OPEN → HALF_OPEN → CLOSED captured. |
| [Day-12-Kafka ](Lab_Practice_Exercises/Day-12-Kafka/README.md) | Kafka student-events producer, consumer and durable Marks workflow. | 8761, 8080–8083, 9092 | Build, 3 unit tests, Kafka 4.4 broker verified; live Newman 25 requests / 28 assertions passed (`verification/newman-run.txt`). |
| [Day-13-GenAI-Backend-Mini-Project ](Lab_Practice_Exercises/Day-13-GenAI-Backend-Mini-Project/README.md) | Integrated student backend mini-project with gateway, Feign, resilience, Kafka and Swagger; AI assistance disclosure. | 8761, 8080–8083, 9092 | Build, 10 unit tests passed; live Newman 25 requests / 28 assertions passed (`verification/newman-run.txt`) and Swagger UI screenshot (`verification/swagger-student.png`). |
| [Day-14-React-Setup ](Lab_Practice_Exercises/Day-14-React-Setup/README.md) | React/Vite setup and JSX fundamentals. | 5114 | Production build and genuine browser/HTTP check passed. |
| [Day-15-React-Components ](Lab_Practice_Exercises/Day-15-React-Components/README.md) | Reusable React components and composition. | 5115 | Production build and component/browser checks passed. |
| [Day-16-React-Props-State ](Lab_Practice_Exercises/Day-16-React-Props-State/README.md) | Props, useState, counter, marks calculator and student search. | 5116 | Production build and component/browser checks passed. |
| [Day-17-React-Events-Refs-Lifecycle ](Lab_Practice_Exercises/Day-17-React-Events-Refs-Lifecycle/README.md) | Events, refs and lifecycle/hooks. | 5117 | Production build and real browser/component checks passed. |
| [Day-18-React-Forms ](Lab_Practice_Exercises/Day-18-React-Forms/README.md) | Controlled forms and validation. | 5118 | Production build, validation and browser checks passed. |
| [Day-19-React-HOC-RenderProps ](Lab_Practice_Exercises/Day-19-React-HOC-RenderProps/README.md) | Higher-order components and render props. | 5119 | Production build, component checks and real Chromium passed. |
| [Day-20-React-Context-Router ](Lab_Practice_Exercises/Day-20-React-Context-Router/README.md) | Context and React Router. | 5120 | Production build and component/browser checks passed. |
| [Day-21-React-Routing-NodeJS ](Lab_Practice_Exercises/Day-21-React-Routing-NodeJS/README.md) | React routing, dynamic IDs and real Node REST API. | 5121; Node API 3021 | Live browser and Node integration; Newman 3 assertions passed. |
| [Day-22-React-Backend-Integration ](Lab_Practice_Exercises/Day-22-React-Backend-Integration/README.md) | React UI connected to a real Spring REST API for CRUD. | 5122; Spring API 8022 | Maven/JUnit and Vite build; Newman 14 requests / 30 assertions; actual browser CRUD screenshots. |
| [Day-24-TypeScript ](Lab_Practice_Exercises/Day-24-TypeScript/README.md) | TypeScript types, interfaces and student calculation. | CLI | Compiled and executed; total 193.50, average 64.50, 2 passed. |
| [Day-25-Angular-CLI ](Lab_Practice_Exercises/Day-25-Angular-CLI/README.md) | Angular CLI, project structure and component basics. | 4200 | Production build and genuine browser screenshot passed. |
| [Day-26-Angular-Data-Binding ](Lab_Practice_Exercises/Day-26-Angular-Data-Binding/README.md) | Interpolation, property/event/two-way binding. | 4200 | Production build and actual name/marks interactions passed. |
| [Day-27-Angular-Directives-Pipes ](Lab_Practice_Exercises/Day-27-Angular-Directives-Pipes/README.md) | Directives and pipes, filtering and formatting. | 4200 | Production build and actual filters/pipes browser checks passed. |
| [Day-28-Angular-Component-Communication ](Lab_Practice_Exercises/Day-28-Angular-Component-Communication/README.md) | Parent/child component communication. | 4200 | Production build and real communication browser check passed. |
| [Day-29-Angular-Lifecycle ](Lab_Practice_Exercises/Day-29-Angular-Lifecycle/README.md) | Lifecycle hooks and state transitions. | 4200 | Production build and real lifecycle browser check passed. |
| [Day-30-Angular-Services-DI ](Lab_Practice_Exercises/Day-30-Angular-Services-DI/README.md) | Services, dependency injection and CRUD logic. | 4200 | Production build and real browser interaction passed. |
| [Day-31-Angular-Routing-REST ](Lab_Practice_Exercises/Day-31-Angular-Routing-REST/README.md) | Angular Router, dynamic IDs, HttpClient and Spring/MySQL API. | 4200; API 8080; studentdb_day31 | Build + frontend routing checks + offline SQL; live Newman 10 requests / 18 assertions passed (`evidence/newman-run.txt`). |
| [Day-32-Angular-Forms ](Lab_Practice_Exercises/Day-32-Angular-Forms/README.md) | Template-driven/reactive forms and real student registration API. | 4200; API 8080; studentdb_day32 | Build + form validation + offline SQL; live Newman 10 requests / 18 assertions passed (`evidence/newman-run.txt`). |
| [Day-33-Angular-Material ](Lab_Practice_Exercises/Day-33-Angular-Material/README.md) | Angular Material dashboard, dialogs and database-backed CRUD. | 4200; API 8080; studentdb_day33 | Build + Material UI checks + offline SQL; live Newman 10 requests / 18 assertions passed (`evidence/newman-run.txt`). |

## 3. How to retrieve the project later

GitHub is the durable source for committed **code and documentation**, not the running database or your secrets.

```bash
mkdir -p ~/Projects
cd ~/Projects
git clone https://github.com/MohammedSaalif/WTN-FullStack-Practice.git
cd WTN-FullStack-Practice
git log -1 --oneline
```

Authenticate to your private repository through GitHub. A ZIP download is also fine for running, but a clone retains history. Use the root `README.md` index and each exercise README. Keep the final remote commit SHA after submission, and verify the repository opens in GitHub before deleting a local clone.

### Required tools

| Tool | Working environment / recommendation |
|---|---|
| macOS | Intel Monterey 12.7.6 was used for actual Mac runs. A newer Mac, Linux or Windows with suitable Java/Node/MySQL also works. |
| Java | JDK 21; Mac had 21.0.3. Spring Boot 4.2.1 and Spring Cloud 2026.0.1 as pinned by POMs. |
| Maven | 3.9.11 (or compatible 3.9.x). |
| MySQL | Actual local 8.0.41 used; source docs target MySQL 8.x/8.4. Do not replace with H2. |
| Node.js/npm | Capstone verified with isolated Node 22.14.0. For the entire repo, choose an available version satisfying the individual lockfile/README, notably Angular 22 requires newer Node: 22.22.3+ in the 22 line or 24.15+ LTS; prefer compatible Node 24 LTS on a supported OS. Avoid replacing existing installation on Monterey. |
| Kafka | Apache Kafka 4.4.0, KRaft, local-only listener at 127.0.0.1:9092. |
| Other | Python 3 for capstone smoke test, Git, Chrome/Chromium, Postman Desktop or Web + running Desktop Agent, Newman (CLI). |

Mac setup for each new terminal:
```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
java -version
mvn -version
node -v
npm -v
mysql --version
```

On the original Mac, temporary Node tooling was installed at `~/.local/node` and Kafka at `~/.local/kafka`; these are not part of Git. Only use paths that actually exist. For capstone, use `export PATH="$HOME/.local/node/bin:$PATH"` if that isolated version still exists. For a new OS install JDK/Node/MySQL from supported vendor packages or use an isolated version manager. Use npm ci where the npm lockfile exists; otherwise npm install as documented.

### Private environment and fresh database setup

The original Mac used a private, Git-ignored **root .env** with a restricted WTN MySQL account. No .env or passwords should ever go to GitHub. Preserve credentials in a password manager or encrypted backup separate from the repo, or recreate new credentials when starting from fresh databases. The template `Capstone_Project/Backend/.env.example` lists the environment variable names.

```bash
# From repo root, only if no .env already exists:
cp -n Capstone_Project/Backend/.env.example .env
chmod 600 .env
# Open .env locally and fill real local DB_USERNAME, DB_PASSWORD, JWT_SECRET,
# ADMIN_PASSWORD and DEMO_AGENT_PASSWORD. Use distinct strong passwords.
# The root password is only required for the optional Compose setup.
# The app DB account must be restricted to its own WTN schemas.
# Generate a JWT secret locally, e.g. openssl rand -hex 32; keep it private.
set -a
source .env
set +a
```

Set DB_HOST=127.0.0.1, DB_PORT=3306, KAFKA_SERVERS=127.0.0.1:9092, EUREKA_URL=http://127.0.0.1:8761/eureka/, FRONTEND_ORIGIN=http://localhost:5173. Admin and agent email addresses may be the fictional template values. Do not set a stale DB_URL globally: it can override the per-day database selection. Local gateway origin policy is intentionally restricted. Use `http://localhost:5173` for browser login and registration (not the numeric IP unless allowed by the final reviewed config).

Start MySQL if not already running. Check for port collisions rather than stopping unrelated processes. On a fresh installation, create the separate schemas using each lab's database/schema.sql; execute data.sql only for fresh, empty demo schemas as documented, and verify the actual seed. Use a MySQL administrator to create a restricted local account (e.g., `wtn_local`@127.0.0.1) with privileges only on the following 33 WTN schemas, not all databases. The previously supplied local database setup helper can automate this when retained privately; it is not required to recover.

| Group | Databases |
|---|---|
| Days 02–06 | studentdb, studentdb_advanced, studentdb_validation, studentdb_testing, studentdb_docs |
| Days 08–13 | For each day08 through day13: dayNN_studentdb, dayNN_coursedb, dayNN_marksdb (18 total) |
| Days 31–33 | studentdb_day31, studentdb_day32, studentdb_day33 |
| EstateBridge | real_auth, real_users, real_properties, real_search, real_enquiry, real_visit, real_notifications |

Use `mysql -u root -p < database/schema.sql` from the appropriate lab folder (administrator password is prompted). Follow the individual README for data/verify SQL, grants and credentials. **Never re-run seed SQL against unrelated or non-disposable existing data.** Day 01 and Day 07 are in-memory; no MySQL required. For all apps, know that JARs, node_modules, build and compiler caches are generated and can be rebuilt.

## 4. How to run the labs

Run only one day at a time, stopping your own launched server with Ctrl+C when finished. Multiple days share 8080 or other ports. Before starting, verify actual listener ownership:

```bash
lsof -nP -iTCP:8080 -sTCP:LISTEN
# If occupied, inspect its PID, cwd and intended app. Never kill blindly.
```

### Days 01–07: Spring Boot single application

From the repo root (substitute the day folder from the index):
```bash
set -a; source .env; set +a    # needed for DB-backed labs
cd Lab_Practice_Exercises/Day-05-Spring-Testing
mvn clean test package
mvn spring-boot:run
```
Alternatively use the exact built JAR given in that day README. For Day 01/07 testing no credentials required. Start database-dependent tests only after MySQL and the intended day schema are ready. In a second terminal run `newman run postman/collection.json` from the same exercise folder (install Newman in an isolated npm tools directory or use `npx newman run postman/collection.json`). For the real Postman UI import the same JSON, select the Desktop Agent, and execute the collection in order; it captures generated IDs. Day 06 additionally visit http://localhost:8080/swagger-ui/index.html and http://localhost:8080/v3/api-docs.

### Days 08–13: Microservices

```bash
# in the chosen Day-08... through Day-13... folder
mvn clean package
```
Start the packaged JARs using separate terminals, all with the same local environment loaded (jar paths from each day README).
- Day 08: course (8082), marks (8083), student (8081).
- Day 09: Eureka (8761), course, marks, student. Wait for discovery.
- Days 10–13: Eureka, course, marks, student, gateway (8080). Gateway adds /api routes. Direct/gateway checks should agree.
- Days 12–13: start Kafka before services and create the student-events topic if absent. Day 11: confirm the circuit breaker's CLOSED, OPEN, HALF_OPEN, CLOSED cycle by stopping/restarting only the Course app that you launched, following its README; no unrelated process kills.
- Run the checked-in collection with Newman or the actual Postman UI; wait for genuine ready/registration before testing.

Kafka fresh install: download the official Apache Kafka distribution (https://kafka.apache.org/downloads) for 4.4.0, unpack in a project-specific local folder, configure KRaft local-only listener and advertised address, controller quorum, and a dedicated log directory. Follow Day 12 README: format the storage with a generated cluster ID **only on a new empty dedicated Kafka directory**, then run the broker. On existing storage, do not format. Use `bin/kafka-topics.sh --bootstrap-server 127.0.0.1:9092 --create --if-not-exists --topic student-events --partitions 1 --replication-factor 1` for labs 12–13. Capstone uses its own event topics. The optional capstone Compose file configures broker and MySQL on loopback; do not start it while your existing services already use those ports.

### Days 14–22: React

```bash
cd Lab_Practice_Exercises/Day-14-React-Setup  # choose the day
npm ci     # or npm install if no lockfile
npm test   # if that project defines the test script
npm run build
npm run dev
```
Ports are 5114–5122 by day; check README. Day 21 starts real Node API via `npm run server` (3021) in a separate terminal; test via `npm run test:server`. Day 22 starts the actual Spring backend under its backend project; use `mvn test package` and JAR/start command from the day README (8022), then start the React UI at 5122. No mock API substituted for real integration.

### Day 24: TypeScript

```bash
cd Lab_Practice_Exercises/Day-24-TypeScript
npm ci
npm run build
npm start
```
This is a CLI exercise. Output is the student table/statistics.

### Days 25–33: Angular

Use the Node version compatible with Angular as pinned in the README. Day 25 through Day 30 run frontend logic standalone. Day 31–33 must run real Spring Boot API from that day's backend/ against its own MySQL schema; explicitly set the correct DB_URL according to README (day31/32/33) then `mvn spring-boot:run` there (8080). In another terminal, return to day root:
```bash
npm ci
npm run build
npm start
```
Open http://localhost:4200. Choose one day at a time. For live integration verify create/read/update/delete or respective form submission and inspect actual server response. Real browser screenshots and existing tests are under each day's evidence/screenshots/verification directory.

## 5. EstateBridge capstone

### Architecture

Browser (React/Vite 5173) → same-origin /api proxy → API Gateway (8080) → Eureka-discovered business services. Auth issues signed JWT; gateway and each service enforce authorization. Each domain owns its MySQL schema; Feign supports synchronous service calls; Kafka events update search and generate notifications asynchronously; Resilience4J handles selected dependency failures. Frontend never talks directly to MySQL. Map is Leaflet with OpenStreetMap tiles (requires internet; addresses still visible).

| Component | Port | Persistence / job |
|---|---:|---|
| React frontend | 5173 | Search/detail, account registration, login, account-specific enquiry/visit/notification and management views |
| Eureka | 8761 | Service registry |
| API Gateway | 8080 | Routes /api; JWT/CORS |
| auth-service | 8081 | real_auth; account/password hashes/signed JWT |
| user-service | 8082 | real_users; profiles, role and ownership context |
| property-service | 8083 | real_properties; listings, image metadata, deals |
| search-service | 8084 | real_search; indexed search projection |
| enquiry-service | 8085 | real_enquiry; leads and statuses |
| visit-service | 8086 | real_visit; scheduled, confirmed or cancelled visits |
| notification-service | 8087 | real_notifications; event-driven notifications, read state |
| MySQL | 3306 | Separate schemas |
| Kafka/KRaft | 9092 | Event bus |

Backend **11 Maven modules** including parent/common and 9 executable applications. Files: `Capstone_Project/README.md`, `documentation/architecture.md`, `database-design.md`, `api.md`, `events.md`, `testing.md`, `demo.md`, `genai-notes.md` and `frontend/README.md`. See the Postman collection under `postman/`.

### Local restart: practical workflow

1. Start MySQL with seven schemas from `Capstone_Project/Backend/database/schema.sql` and restricted database permissions. Start local Kafka with its existing dedicated KRaft configuration.
2. Load the root .env and JDK21. Use the final start-local.sh that registers loopback in Eureka; the initial version had a 500 caused by advertising LAN IP while binding to loopback. The fixed local script defaults to 127.0.0.1 and uses root .env as a fallback.
3. Start all nine services:
```bash
# in root WTN-FullStack-Practice
set -a; source .env; set +a
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
export EUREKA_INSTANCE_IP_ADDRESS=127.0.0.1
cd Capstone_Project/Backend
mvn clean package
bash scripts/start-local.sh
```
This terminal should remain open; the script's trap stops its own services when interrupted. Wait for Eureka registrations and confirm:

```bash
curl -fsS http://localhost:8761/actuator/health
curl -fsS http://localhost:8080/api/search
```

4. In a second terminal, using the compatible isolated Node tool if needed:
```bash
cd ~/Projects/WTN-FullStack-Practice/Capstone_Project/Frontend
npm ci
npm test
npm run build
npm run dev
```
Adjust the checkout path to where you cloned it. Open **http://localhost:5173**. Do not sign in at the alternative IP if CORS rejects it. Eureka: http://localhost:8761. Gateway API: http://localhost:8080/api.
5. Use configured admin and demo-agent emails/passwords privately from your .env. New customer/owner/agent can register; public registration must not grant ADMIN. Agent/owner account uses AGENT role with ownerType distinction. Signing out or refreshing clears memory-only JWT, so re-login as necessary.

### Demo data / restoration

Search can be empty on a fresh database or after the smoke test removes its test listing. Log in as the demo agent and create fictional listings; include title, complete address, city Vijayawada, locality Benz Circle, BHK, type, purpose, price, description and coordinates. Upload only permitted demo images. Kafka updates the search index; allow it to catch up and refresh Explore. The checked-in `database/data.sql` provides three sample listings, but **use it only on a fresh demo schema after confirming bootstrap admin ID 1 and demo agent ID 2**; otherwise create via agent UI. On the tested Mac, six fictional listings were created through live APIs. GitHub does not store current MySQL rows or runtime uploads (property-service's UPLOAD_DIR defaults to uploads under its launch working directory).

### Actual demonstration journey

1. Register a fictional customer, sign in.
2. Browse/filter a 2BHK Vijayawada listing, open details, gallery/map.
3. Submit an enquiry and schedule a future site visit.
4. Sign in as the listing agent; view listing dashboard, respond to enquiry and confirm scheduled visit.
5. Sign back in as the customer; refresh visits/notifications and see confirmation, mark notification read.
6. Sign in as configured admin; view actual users, listings, enquiries and site visit statistics.

### Tests and evidence already produced

- Initial cloud: 14 backend tests passed, all executable applications built, actual SQL offline initialization. Vite build and six frontend validation tests passed.
- Mac: nine services started against actual MySQL 8.0.41/Kafka. Fixed a reproducible Eureka loopback startup issue, duplicate AGENT email in `smoke.py`, and `GatewaySecurity.java` loopback CORS (`localhost` and `127.0.0.1`). Full Python acceptance reported **38/38 live HTTP assertions passed in 33 seconds**, and Newman ran `postman/collection.json` against the live stack with **33 requests / 37 assertions passed (0 failures)** in 10.2s (`documentation/evidence/postman-newman-run.txt`). Saved `documentation/evidence/smoke-acceptance-results.txt`.
- Vite actual localhost browser works; user signed in as customer, agent and admin. Seven genuine screenshots under `documentation/evidence/live-browser-review/` show logged-in search, agent management and admin dashboards, enquiries and visits. Admin counts at capture: **13 accounts, 6 listings, 2 enquiries, 3 visits** (demo data only). Chrome tab strip removed from one screenshot, no application data altered.
- Formal evidence: see final `VERIFICATION_STATUS.md`, original source READMEs and actual log files. Any remaining missing Postman GUI/authenticated browser evidence should remain explicitly pending; do not treat CLI results as GUI proof.

For retest, use disposable WTN demo databases, not production:
```bash
cd ~/Projects/WTN-FullStack-Practice
set -a; source .env; set +a
cd Capstone_Project/Backend
python3 scripts/smoke.py
```
Tests perform real writes and create demo accounts; after the smoke test its test listing is removed. The script may leave other demo records. Use fresh data or unique test registrations as documented. For viva, know how JWT, role checks, REST status codes, Eureka/Feign, Gateway routing, Kafka projection and idempotent notifications, SQL uniqueness constraints and React state cooperate.

## 6. Before removing files or stopping the Mac services

**Do not delete anything until the final commit is actually on GitHub, the instructor has access and the submission link is sent.** Remove temporary lab files only when no test/build is running. Confirm final review includes all logs/screenshots, capstone startup/smoke fixes, README and this file. Use git status --short, git diff --stat, and git diff --cached --stat. Inspect changed files for secrets privately. Confirm .env is ignored using `git check-ignore .env`; don't print .env contents in chat or recordings. Stage only reviewed project files. After approved commit + push, compare `git rev-parse HEAD` with `git ls-remote origin refs/heads/main` (or actual branch). A clean status and matching remote SHA establish source is uploaded. Verify GitHub UI includes the latest evidence. Keep the repo private unless specifically required to change visibility.

### Keep privately (not GitHub)

- Final GitHub URL and commit SHA, rubric, this manual, original input/assignment brief if not in repository, and submission confirmation.
- .env secret values in an encrypted password manager/secure backup. If demo account passwords are discarded, recreate new DBs and bootstrap new admin/agent accounts; do not try to recover old plaintext passwords from hashes.
- If you want **exactly the same six listings/accounts/enquiries/visits/images** later, create a private backup of only the seven real_* schemas and actual upload directory before cleanup. Use MySQL `mysqldump` with `-p` so password is prompted, `--single-transaction --databases real_auth real_users real_properties real_search real_enquiry real_visit real_notifications`, encrypt the resulting SQL and image directory offline. Do not commit dumps; password hashes and user records are sensitive. Restore only to an intended isolated database server; leave existing unrelated schemas alone. Otherwise, use the checked-in SQL and create new fake listings; exact runtime state is not necessary for the code to run.

### Reclaim disk safely after review & push

The Mac hit 99% disk capacity during builds. Lab generated Maven targets occupied approximately 1.5 GB and were removed, npm content cache was approximately 4.2 GB and cleared; 5.4 GiB free was reported after capstone build/setup. The original measured sizes also included shared Maven repository (~974 MB), npm cache and isolated runtime/Kafka directories. Builds recreate these. **Measure current sizes before deleting** because earlier numbers may no longer apply.

```bash
df -h /System/Volumes/Data
du -sh ~/Desktop/WTN-Final-Submission ~/.m2/repository ~/.npm ~/.local/node ~/.local/kafka /tmp/wtn* 2>/dev/null
```

- Stop only WTN-owned processes: Ctrl+C in the capstone start-local and Vite terminals, then stop the dedicated Kafka broker you started (not an unrelated broker). Leave unrelated MySQL and existing JDK/Maven/Node tools alone.
- After reviewed push, generated target, node_modules, dist, .angular directories within this WTN checkout and local runtime logs can be removed. Evidence folders are NOT build caches. Prefer moving the entire verified final WTN clone to Trash only after separately preserving .env/private demo backups and checking GitHub. No need to remove another older project clone unless you verify it has no unsaved work.
- WTN-only temp tool folders, downloaded Kafka/Node distributions and WTN KRaft log directory can be removed after confirming no other process or project uses them. Do not delete ~/.local wholesale. Removing Kafka logs means topic offsets/events will not be restored; fresh broker will re-create topics as configured.
- Shared ~/.m2/repository and ~/.npm are not project-specific; keep them if used for other work, or clear individual safe caches only if desired (dependencies will be downloaded again). Do not uninstall MySQL, JDK, Maven, Postman, Node or other development tools merely because this project is finished.
- Dropping the isolated WTN schemas and dedicated account is **optional and irreversible**, and should be a separately confirmed, backed-up cleanup. Do not drop any unrelated database. Restore from source SQL for fresh synthetic data. No schema deletion should be executed merely from this checklist.

## 7. Deployment assessment (30 December 2026)

Full EstateBridge is more than a static website: it needs nine Java processes, a real MySQL server, Kafka, persistent file uploads and secure HTTPS/API routing. GitHub hosting of code does not run these services. A free static frontend alone would not be a working application unless connected to a real hosted gateway.

- [Render free plan](https://render.com/docs/free): 750 shared free instance-hours/month, idle spin-down, no persistent disks on free services, and free PostgreSQL expires after 30 days. It does not provide a suitable permanent free full deployment of this MySQL/Kafka architecture.
- [Railway free plan](https://docs.railway.com/pricing/free-plan): small limited free resource allowance; insufficient to rely on for all services, database, Kafka and persistent files. [Pricing](https://docs.railway.com/pricing) can change; verify limits before committing.
- [Oracle Cloud Always Free](https://docs.oracle.com/en-us/iaas/Content/FreeTier/freetier_topic-Always_Free_Resources.htm): a promising **conditional** option if an eligible ARM Ampere VM can be provisioned in the home region. The current free allocation is 1,500 OCPU-hours and 9,000 GB-hours per month (about 2 OCPUs / 12 GB continuously), geographically/capacity constrained; idle resources may be reclaimed. A single Linux VM can potentially run the Java stack, MySQL, Kafka and a reverse proxy with appropriate memory limits. Requires signup/account verification, provisioning, ARM-compatible runtime/container images, domain or HTTPS configuration, secrets management, persistent volume, private service network and monitoring. Not a one-click deployment; do not claim it has been deployed or guarantee availability.
- A public site must expose only HTTPS frontend/gateway, not MySQL, Kafka, Eureka or internal APIs. Replace localhost-only proxy/startup config with reviewed cloud equivalents, configure allowed origin, JWT/credential secrets and firewall, use non-sensitive demo data, prevent unauthorized admin access and protect uploads. Do not expose the current Mac localhost via tunnel. Do not turn the private repo public to get free hosting.

**Recommendation:** finish the academic submission with verified local evidence first. Keep the original code intact. Revisit an eligible free VM only after confirming account, resources and spending policy; test the same full acceptance flow in the deployed environment. No new account, public endpoint or paid service was created as part of this handover.

---

Primary execution references: [root README](README.md), [verification status](VERIFICATION_STATUS.md), [verification guide](VERIFICATION_GUIDE.md), [capstone README](Capstone_Project/README.md), [frontend README](Capstone_Project/Frontend/README.md). The exact per-day commands and versions in those files are authoritative. 

