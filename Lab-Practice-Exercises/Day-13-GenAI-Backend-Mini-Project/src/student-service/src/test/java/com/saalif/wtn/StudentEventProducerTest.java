package com.saalif.wtn;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaTemplate;
import tools.jackson.databind.ObjectMapper;
import java.util.concurrent.CompletableFuture;
import org.mockito.ArgumentCaptor;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class StudentEventProducerTest {
  @Test @SuppressWarnings("unchecked")
  void publishUsesAssignedStudentIdAndSerializesRealEvent() {
    KafkaTemplate<String,String> kafka=mock(KafkaTemplate.class);
    when(kafka.send(eq("student-events"),eq("9"),anyString())).thenReturn(CompletableFuture.completedFuture(null));
    ObjectMapper mapper=new ObjectMapper();
    new StudentEventProducer(kafka,mapper).publish(new Student(9L,"Nila","CSE","nila@example.edu",88));
    ArgumentCaptor<String> body=ArgumentCaptor.forClass(String.class);
    verify(kafka).send(eq("student-events"),eq("9"),body.capture());
    StudentEvent event=mapper.readValue(body.getValue(),StudentEvent.class);
    assertEquals(9,event.studentId());assertEquals("Nila",event.studentName());assertEquals("CSE",event.department());
  }
}
