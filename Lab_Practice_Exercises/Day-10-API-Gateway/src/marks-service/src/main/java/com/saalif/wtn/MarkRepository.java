package com.saalif.wtn;
    import java.util.*;
    import org.springframework.jdbc.core.JdbcTemplate;
    import org.springframework.jdbc.core.RowMapper;
    import org.springframework.jdbc.support.GeneratedKeyHolder;
    import org.springframework.stereotype.Repository;
    import java.sql.Statement;
    @Repository
    public class MarkRepository {
      private final JdbcTemplate jdbc;
      private final RowMapper<Mark> mapper=(rs,num)->new Mark(rs.getLong("id"),rs.getLong("student_id"), rs.getLong("course_id"), rs.getDouble("marks"));
      public MarkRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
      public List<Mark> findAll(){return jdbc.query("SELECT id, student_id, course_id, marks FROM marks ORDER BY id",mapper);}
      public Optional<Mark> findById(long id){return jdbc.query("SELECT id, student_id, course_id, marks FROM marks WHERE id=?",mapper,id).stream().findFirst();}
      public Mark insert(Mark value){
        GeneratedKeyHolder keys=new GeneratedKeyHolder();
        jdbc.update(connection->{
          var ps=connection.prepareStatement("INSERT INTO marks (student_id, course_id, marks) VALUES (?, ?, ?)",Statement.RETURN_GENERATED_KEYS);
          ps.setLong(1,value.studentId()); ps.setLong(2,value.courseId()); ps.setDouble(3,value.marks()); return ps;
        },keys);
        return findById(Objects.requireNonNull(keys.getKey()).longValue()).orElseThrow();
      }
      public boolean update(long id,Mark value){return jdbc.update("UPDATE marks SET student_id=?, course_id=?, marks=? WHERE id=?", value.studentId(), value.courseId(), value.marks(), id)>0;}
      public boolean delete(long id){return jdbc.update("DELETE FROM marks WHERE id=?",id)>0;}
    }
