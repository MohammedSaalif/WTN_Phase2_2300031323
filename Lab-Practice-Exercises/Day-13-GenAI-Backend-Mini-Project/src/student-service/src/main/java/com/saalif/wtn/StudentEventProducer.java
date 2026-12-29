package com.saalif.wtn;
            import org.springframework.kafka.core.KafkaTemplate;
            import org.springframework.stereotype.Service;
            import org.springframework.http.HttpStatus;
            import org.springframework.web.server.ResponseStatusException;
            import tools.jackson.databind.ObjectMapper;
            import java.util.concurrent.TimeUnit;
            @Service
            public class StudentEventProducer{
              private final KafkaTemplate<String,String> kafka;
              private final ObjectMapper mapper;
              public StudentEventProducer(KafkaTemplate<String,String> kafka,ObjectMapper mapper){this.kafka=kafka;this.mapper=mapper;}
              public void publish(Student student){
                try{
                  StudentEvent event=new StudentEvent(student.studentId(),student.studentName(),student.department(),student.email());
                  kafka.send("student-events",String.valueOf(student.studentId()),mapper.writeValueAsString(event)).get(8,TimeUnit.SECONDS);
                }catch(InterruptedException ex){
                  Thread.currentThread().interrupt();throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Registration event interrupted",ex);
                }catch(Exception ex){throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Registration event could not be delivered",ex);}
              }
            }
