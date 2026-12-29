package com.saalif.wtn;
            import org.springframework.kafka.annotation.KafkaListener;
            import org.springframework.jdbc.core.JdbcTemplate;
            import org.springframework.stereotype.Service;
            import tools.jackson.databind.ObjectMapper;
            import java.util.List;
            @Service
            public class StudentEventConsumer{
              private final JdbcTemplate jdbc;
              private final ObjectMapper mapper;
              public StudentEventConsumer(JdbcTemplate jdbc,ObjectMapper mapper){this.jdbc=jdbc;this.mapper=mapper;}
              @KafkaListener(topics="student-events",groupId="marks-registration-consumer")
              public void receive(String message){
                StudentEvent event=mapper.readValue(message,StudentEvent.class);
                jdbc.update("INSERT INTO student_registrations(student_id,student_name,department,email) VALUES(?,?,?,?) ON DUPLICATE KEY UPDATE student_name=VALUES(student_name),department=VALUES(department),email=VALUES(email)",event.studentId(),event.studentName(),event.department(),event.email());
              }
              public List<StudentEvent> registrations(){
                return jdbc.query("SELECT student_id,student_name,department,email FROM student_registrations ORDER BY student_id",(rs,num)->new StudentEvent(rs.getLong(1),rs.getString(2),rs.getString(3),rs.getString(4)));
              }
            }
