SELECT department,COUNT(*) AS students FROM day13_studentdb.students GROUP BY department;
        SELECT student_id,course_id,marks FROM day13_marksdb.marks WHERE marks>80;
        SELECT student_id,student_name,department FROM day13_marksdb.student_registrations ORDER BY student_id;
