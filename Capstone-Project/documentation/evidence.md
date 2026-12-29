# Verified evidence and remaining requirements

## MySQL evidence (actual engine, offline)
MySQL Community Server 8.4.10 executed `database/schema.sql` and `database/data.sql` in its documented initialization/bootstrap mode. The fresh datadir initialization completed successfully. `SELECT ... INTO OUTFILE` returned:
- [tables.tsv](evidence/tables.tsv): ten real database tables across seven distinct schemas.
- [properties.tsv](evidence/properties.tsv): three fictional seeded property records, including Vijayawada 2BHK rent ₹18,000 and 2BHK sale ₹52,00,000.
- [search.tsv](evidence/search.tsv): three corresponding search projection records.
- [constraints.tsv](evidence/constraints.tsv): actual MySQL index metadata, including unique agent slot and notification event/recipient keys.

This is SQL execution evidence, not a live JPA or API test. The cloud's MySQL server socket permission prevented a normal listener, so do not infer full backend integration from these files.

## Backend build and runtime
Java 21, Maven 3.9.11, Spring Boot 4.2.1, Spring Cloud 2026.0.1 verified compatible by official Spring Initializr metadata. The common module, Eureka server and gateway successfully compiled and packaged (actual Maven BUILD SUCCESS). Eureka started its actual Tomcat server on port 8761; startup took 325 seconds in this highly contended cloud environment. Runtime smoke was stopped before checking registration and gateway routes; the gateway runtime has not been independently verified. Auth-service compiled and ran 6 JUnit/Mockito/MockMvc tests: zero failures, errors or skips. Actual JWT signature and claims were decoded successfully in the token unit test. User-service, property-service and search-service compiled and packaged. Property ownership test and two search JSON-projection tests passed (9 backend tests total so far). Enquiry, visit and notification services also compiled and packaged successfully. Final Maven business-reactor BUILD SUCCESS. All nine executable Spring Boot JAR structures inspected. Final aggregate: 14 tests, 0 failures, 0 errors, 0 skipped (Auth 6, Property 1, Search 2, Enquiry circuit 1, Visit 2, Notification 2). See actual Maven summaries and Surefire text outputs in evidence/. Parsed ten YAML files, eleven Maven POMs, Postman JSON, and Python acceptance-script syntax. No screenshot or result has been fabricated.

## Manual/reproduction
Use `scripts/smoke.py` and the genuine Postman collection once a reachable MySQL/Kafka environment runs. Full end-to-end acceptance, frontend browser demo and real Postman UI screenshots remain pending.
