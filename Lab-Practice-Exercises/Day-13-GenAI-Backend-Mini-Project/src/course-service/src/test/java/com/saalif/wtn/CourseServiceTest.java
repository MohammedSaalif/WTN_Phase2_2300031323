package com.saalif.wtn;
        import org.junit.jupiter.api.Test;
        import org.springframework.web.server.ResponseStatusException;
        import java.util.Optional;
        import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;
        class CourseServiceTest {
          private final CourseRepository repository=mock(CourseRepository.class);
          private final CourseService service=new CourseService(repository);
          @Test void getReturnsStoredValue(){
            Course value=new Course(1L,"Operating Systems", 4);
            when(repository.findById(1L)).thenReturn(Optional.of(value));assertEquals(value,service.get(1L));
          }
          @Test void missingValueIsNotFound(){
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertEquals(404,assertThrows(ResponseStatusException.class,()->service.get(99)).getStatusCode().value());
          }
        }
