package com.saalif.wtn;
        import org.junit.jupiter.api.Test;
        import org.springframework.web.server.ResponseStatusException;
        import java.util.Optional;
        import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;
        class StudentServiceTest {
          private final StudentRepository repository=mock(StudentRepository.class);
          private final StudentEventProducer producer=mock(StudentEventProducer.class);
          private final StudentService service=new StudentService(repository,producer);
          @Test void createPublishesSavedStudent(){
            Student input=new Student(null,"Amina","CSE","a@example.edu",80);
            Student saved=new Student(9L,"Amina","CSE","a@example.edu",80);
            when(repository.insert(input)).thenReturn(saved);
            assertEquals(saved,service.create(input));verify(producer).publish(saved);
          }
          @Test void invalidStudentIsRejected(){
            assertThrows(ResponseStatusException.class,()->service.create(new Student(null,"","CSE","bad",120)));
            verifyNoInteractions(repository,producer);
          }
          @Test void missingStudentIsNotFound(){
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertEquals(404,assertThrows(ResponseStatusException.class,()->service.get(99)).getStatusCode().value());
          }
        }
