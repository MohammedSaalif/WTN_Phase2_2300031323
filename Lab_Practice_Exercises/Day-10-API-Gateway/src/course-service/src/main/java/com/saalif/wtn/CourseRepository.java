package com.saalif.wtn;
    import java.util.*;
    import org.springframework.jdbc.core.JdbcTemplate;
    import org.springframework.jdbc.core.RowMapper;
    import org.springframework.jdbc.support.GeneratedKeyHolder;
    import org.springframework.stereotype.Repository;
    import java.sql.Statement;
    @Repository
    public class CourseRepository {
      private final JdbcTemplate jdbc;
      private final RowMapper<Course> mapper=(rs,num)->new Course(rs.getLong("id"),rs.getString("course_name"), rs.getInt("credits"));
      public CourseRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
      public List<Course> findAll(){return jdbc.query("SELECT id, course_name, credits FROM courses ORDER BY id",mapper);}
      public Optional<Course> findById(long id){return jdbc.query("SELECT id, course_name, credits FROM courses WHERE id=?",mapper,id).stream().findFirst();}
      public Course insert(Course value){
        GeneratedKeyHolder keys=new GeneratedKeyHolder();
        jdbc.update(connection->{
          var ps=connection.prepareStatement("INSERT INTO courses (course_name, credits) VALUES (?, ?)",Statement.RETURN_GENERATED_KEYS);
          ps.setString(1,value.courseName()); ps.setInt(2,value.credits()); return ps;
        },keys);
        return findById(Objects.requireNonNull(keys.getKey()).longValue()).orElseThrow();
      }
      public boolean update(long id,Course value){return jdbc.update("UPDATE courses SET course_name=?, credits=? WHERE id=?", value.courseName(), value.credits(), id)>0;}
      public boolean delete(long id){return jdbc.update("DELETE FROM courses WHERE id=?",id)>0;}
    }
