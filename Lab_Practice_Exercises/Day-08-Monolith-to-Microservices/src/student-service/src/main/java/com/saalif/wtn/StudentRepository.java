package com.saalif.wtn;
    import java.util.*;
    import org.springframework.jdbc.core.JdbcTemplate;
    import org.springframework.jdbc.core.RowMapper;
    import org.springframework.jdbc.support.GeneratedKeyHolder;
    import org.springframework.stereotype.Repository;
    import java.sql.Statement;
    @Repository
    public class StudentRepository {
      private final JdbcTemplate jdbc;
      private final RowMapper<Student> mapper=(rs,num)->new Student(rs.getLong("id"),rs.getString("student_name"), rs.getString("department"), rs.getString("email"), rs.getDouble("marks"));
      public StudentRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
      public List<Student> findAll(){return jdbc.query("SELECT id, student_name, department, email, marks FROM students ORDER BY id",mapper);}
      public Optional<Student> findById(long id){return jdbc.query("SELECT id, student_name, department, email, marks FROM students WHERE id=?",mapper,id).stream().findFirst();}
      public Student insert(Student value){
        GeneratedKeyHolder keys=new GeneratedKeyHolder();
        jdbc.update(connection->{
          var ps=connection.prepareStatement("INSERT INTO students (student_name, department, email, marks) VALUES (?, ?, ?, ?)",Statement.RETURN_GENERATED_KEYS);
          ps.setString(1,value.studentName()); ps.setString(2,value.department()); ps.setString(3,value.email()); ps.setDouble(4,value.marks()); return ps;
        },keys);
        return findById(Objects.requireNonNull(keys.getKey()).longValue()).orElseThrow();
      }
      public boolean update(long id,Student value){return jdbc.update("UPDATE students SET student_name=?, department=?, email=?, marks=? WHERE id=?", value.studentName(), value.department(), value.email(), value.marks(), id)>0;}
      public boolean delete(long id){return jdbc.update("DELETE FROM students WHERE id=?",id)>0;}
    }
