# Remaining execution evidence — WTN Phase 2

This repository contains the lab exercises and capstone implementation. Use the per-day README and the verification status report for the exact evidence already collected. Do not interpret a compiled project, an offline database initialization, or a CLI API run as a verified live database/browser workflow.

## Before submission

1. On a machine with a full JDK 21, Maven, Node.js, npm, MySQL 8.4 and Kafka (KRaft mode) available, check the versions in each README. Use the same machine for the backend and Postman. Start separate projects one at a time if they use the same port.
2. Create the local test databases using the SQL scripts. Set only local test database credentials via the environment variables documented in the corresponding README. Do not commit real credentials or expose localhost publicly.
3. For each API collection, launch the actual application on the specified port, import the collection into Postman Desktop, execute requests in their listed order, and inspect the method, URL, input, response body and status code. Save genuine screenshots into that exercise's screenshots folder. Reuse generated IDs from responses where the collection uses variables.
4. Generate required MySQL Workbench views, Eureka registry, Swagger UI, Resilience4J state, Kafka event and browser screenshots from the real running system.
5. For the capstone, follow Capstone_Project/README.md and documentation/demo.md, including the customer registration, 2BHK Vijayawada search, property detail, enquiry, site visit, agent confirmation, notification and admin dashboard. The real end-to-end smoke script is provided in Capstone_Project/Backend/scripts/smoke.py; it must run against disposable test data, never a production system.
6. Independently capture the capstone browser screenshots for the successful flow. The existing frontend validation evidence is real but does not show a successful DB/API acceptance journey.
7. Review the verification status and all screenshot links. Commit only genuine evidence and reviewed source. Verify the professor can access the private repository according to the submission instructions; grant appropriate access without making it public unless specifically required and authorized.

## Evidence priority

- **Already verified separately:** Day 01 repeatable CLI collection. All API/UI evidence is labeled according to its actual test method.
- **Still required:** genuine Postman graphical UI proof for the specified API exercises and the real live MySQL-based integration runs. A cloud runtime socket restriction prevented starting the networked MySQL instance; real MySQL 8.4 offline schema initialization and SQL checks are supplementary.
- **No fabricated output:** avoid screenshots of mock endpoints or invented success. Keep any failed or pending items labeled clearly.
