package com.saalif.wtn;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import tools.jackson.databind.ObjectMapper;
import static org.mockito.Mockito.*;
class StudentEventConsumerTest {
  @Test void consumedRegistrationUsesExpectedIdAndFields() {
    JdbcTemplate jdbc=mock(JdbcTemplate.class);
    ObjectMapper mapper=new ObjectMapper();
    StudentEvent event=new StudentEvent(9L,"Nila","CSE","nila@example.edu");
    StudentEventConsumer consumer=new StudentEventConsumer(jdbc,mapper);
    consumer.receive(mapper.writeValueAsString(event));
    verify(jdbc).update(contains("ON DUPLICATE KEY UPDATE"),eq(9L),eq("Nila"),eq("CSE"),eq("nila@example.edu"));
  }
}
