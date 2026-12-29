USE day11_studentdb;
INSERT IGNORE INTO students (id,student_name,department,email,marks) VALUES(1,'Nila Sen', 'CSE', 'nila@example.edu', 82.5);

USE day11_coursedb;
INSERT IGNORE INTO courses (id,course_name,credits) VALUES(1,'Operating Systems', 4);

USE day11_marksdb;
INSERT IGNORE INTO marks (id,student_id,course_id,marks) VALUES(1,1, 1, 89.0);
