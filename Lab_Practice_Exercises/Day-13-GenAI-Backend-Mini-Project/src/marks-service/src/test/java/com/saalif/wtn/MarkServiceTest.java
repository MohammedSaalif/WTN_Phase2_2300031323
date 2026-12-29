package com.saalif.wtn;
        import org.junit.jupiter.api.Test;
        import org.springframework.web.server.ResponseStatusException;
        import java.util.Optional;
        import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;
        class MarkServiceTest {
          private final MarkRepository repository=mock(MarkRepository.class);
          private final MarkService service=new MarkService(repository);
          @Test void getReturnsStoredValue(){
            Mark value=new Mark(1L,1, 1, 89.0);
            when(repository.findById(1L)).thenReturn(Optional.of(value));assertEquals(value,service.get(1L));
          }
          @Test void missingValueIsNotFound(){
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertEquals(404,assertThrows(ResponseStatusException.class,()->service.get(99)).getStatusCode().value());
          }
        }
