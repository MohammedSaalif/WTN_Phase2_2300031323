USE studentdb_validation;
SELECT VERSION() AS mysql_version;
SELECT student_id,student_name,department,email,marks FROM students ORDER BY student_id;
