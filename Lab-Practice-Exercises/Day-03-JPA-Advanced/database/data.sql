USE studentdb_advanced;
INSERT IGNORE INTO departments(department_id,name) VALUES (1,'CSE'),(2,'ECE');
INSERT IGNORE INTO courses(course_id,title) VALUES (1,'Java'),(2,'SQL'),(3,'Networking');
INSERT IGNORE INTO addresses(address_id,city,locality) VALUES (1,'Vijayawada','Benz Circle'),(2,'Guntur','Brodipet'),(3,'Vijayawada','Patamata');
INSERT IGNORE INTO students(student_id,student_name,email,marks,department_id,address_id) VALUES
(1,'Nikhil Rao','nikhil.rao@example.test',89,1,1),(2,'Farah Mirza','farah.mirza@example.test',76,2,2),(3,'Aditi Sharma','aditi.sharma@example.test',93,1,3);
INSERT IGNORE INTO student_courses(student_id,course_id) VALUES (1,1),(1,2),(2,3),(3,1),(3,2);
