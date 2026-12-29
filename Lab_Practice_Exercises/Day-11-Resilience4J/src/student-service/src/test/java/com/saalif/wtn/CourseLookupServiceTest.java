package com.saalif.wtn;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourseLookupServiceTest {
  @Test void circuitOpensReturnsFallbackAndClosesAfterRecovery() throws InterruptedException {
    CourseClient client=mock(CourseClient.class);
    when(client.getCourses()).thenThrow(new RuntimeException("simulated unavailable"))
        .thenThrow(new RuntimeException("simulated unavailable"))
        .thenReturn(List.of(new CourseClient.CourseView(1L,"Java",3)));
    CourseLookupService service=new CourseLookupService(client);
    assertEquals("CLOSED", service.state());
    assertEquals(false, service.lookup().get("available"));
    assertEquals(false, service.lookup().get("available"));
    assertEquals("OPEN", service.state());
    long deadline=System.nanoTime()+18_000_000_000L;
    while(!"HALF_OPEN".equals(service.state())&&System.nanoTime()<deadline) Thread.sleep(100);
    assertEquals("HALF_OPEN", service.state());
    assertEquals(true, service.lookup().get("available"));
    assertEquals(true, service.lookup().get("available"));
    assertEquals("CLOSED",service.state());
    verify(client,times(4)).getCourses();
  }
}
