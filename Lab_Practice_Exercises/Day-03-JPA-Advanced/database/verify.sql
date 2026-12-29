USE studentdb_advanced;
SELECT VERSION() AS mysql_version;
SELECT s.student_id,s.student_name,s.marks,d.name AS department,a.city,a.locality FROM students s JOIN departments d ON s.department_id=d.department_id JOIN addresses a ON s.address_id=a.address_id ORDER BY s.student_id;
SELECT s.student_name,c.title FROM student_courses sc JOIN students s ON sc.student_id=s.student_id JOIN courses c ON sc.course_id=c.course_id;
