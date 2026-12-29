package com.saalif.wtn;
import com.saalif.wtn.model.Student;
import com.saalif.wtn.repository.StudentRepository;
import com.saalif.wtn.service.StudentService;
import com.saalif.wtn.exception.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock private StudentRepository repository;
    @InjectMocks private StudentService service;
    private Student student() {
        Student student=new Student("Meera Bose","CSE","meera.bose@example.test",87.0);
        student.setStudentId(10L);return student;
    }
    @Test void createsStudent() {
        Student input=new Student("Meera Bose","CSE","meera.bose@example.test",87.0);
        when(repository.findByEmail(input.getEmail())).thenReturn(Optional.empty());
        when(repository.save(input)).thenReturn(student());
        Student result=service.createStudent(input);
        assertEquals(10L,result.getStudentId());assertEquals("Meera Bose",result.getStudentName());verify(repository).save(input);
    }
    @Test void retrievesStudent() {
        when(repository.findById(10L)).thenReturn(Optional.of(student()));
        assertEquals("Meera Bose",service.getStudentById(10L).getStudentName());verify(repository).findById(10L);
    }
    @Test void throwsWhenStudentMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class,()->service.getStudentById(99L));verify(repository).findById(99L);
    }
    @Test void deletesStudent() {
        when(repository.findById(10L)).thenReturn(Optional.of(student()));
        service.deleteStudent(10L);verify(repository).deleteById(10L);
    }
    @Test void rejectsDuplicateEmail() {
        Student input=student();
        when(repository.findByEmail(input.getEmail())).thenReturn(Optional.of(student()));
        assertThrows(DuplicateStudentException.class,()->service.createStudent(input));verify(repository,never()).save(any());
    }
    @Test void rejectsInvalidMarks() {
        Student input=student();input.setMarks(120.0);
        assertThrows(InvalidMarksException.class,()->service.createStudent(input));verify(repository,never()).save(any());
    }
}
