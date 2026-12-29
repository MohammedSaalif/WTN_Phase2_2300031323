# Verification status

- MySQL schema and seed: **Verified against actual MySQL Community Server 8.4.10** (offline bootstrap, no network). Actual MySQL 8.4.10 initialized a private scratch data directory using the documented --initialize-insecure --init-file mode, with the checked-in schema.sql and data.sql concatenated. SELECT VERSION(), ... INTO OUTFILE exported the records.
- [mysql-initialized-records.tsv](mysql-initialized-records.tsv) contains genuine output, tab-separated columns: version, student_id, student_name, marks, department, city, locality.
- [mysql-student-course-join.tsv](mysql-student-course-join.tsv) contains actual many-to-many relationship query output.
- The ordinary networked server launch was blocked by the execution environment: `Can’t start server: UNIX Socket : Operation not permitted`. A scoped escalation attempt produced the same error. No H2 or other substitute database was used.
- The Spring Boot application could not connect to the local DB in this environment. Live Postman/Newman and full browser/API/DB integration verification remain pending. Existing screenshot files are not fabricated.
