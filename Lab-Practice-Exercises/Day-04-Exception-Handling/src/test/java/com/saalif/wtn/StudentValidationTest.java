package com.saalif.wtn;
import com.saalif.wtn.controller.StudentController;
import com.saalif.wtn.exception.*;
import com.saalif.wtn.model.Student;
import com.saalif.wtn.service.StudentService;
import com.saalif.wtn.repository.StudentRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class StudentValidationTest {
    @Mock StudentRepository repository;
    @InjectMocks StudentService service;
    private MockMvc mvc;
    @BeforeEach void setup() {
        LocalValidatorFactoryBean validator=new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc=MockMvcBuilders.standaloneSetup(new StudentController(service))
                .setControllerAdvice(new GlobalExceptionHandler()).setValidator(validator).build();
    }
    @Test void rejectsInvalidPayloadInMvc() throws Exception {
        mvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON)
                .content("{\"studentName\":\"\",\"department\":\"CSE\",\"email\":\"invalid\",\"marks\":120}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.studentName").exists())
                .andExpect(jsonPath("$.errors.email").exists())
                .andExpect(jsonPath("$.errors.marks").exists());
        verifyNoInteractions(repository);
    }
    @Test void mapsMissingStudentTo404() throws Exception {
        when(repository.findById(999L)).thenReturn(Optional.empty());
        mvc.perform(get("/students/999")).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Student not found with id: 999"));
    }
    @Test void mapsDuplicateTo409() throws Exception {
        Student existing=new Student("Nikhil Rao","CSE","nikhil@example.test",92.0);
        existing.setStudentId(1L);
        when(repository.findByEmail(existing.getEmail())).thenReturn(Optional.of(existing));
        mvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON)
                .content("{\"studentName\":\"Nikhil Rao\",\"department\":\"CSE\",\"email\":\"nikhil@example.test\",\"marks\":90}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Student with email already exists: nikhil@example.test"));
        verify(repository,never()).save(any());
    }
    @Test void serviceRejectsInvalidMarks() {
        Student invalid=new Student("Nikhil Rao","CSE","nikhil@example.test",120.0);
        assertThrows(InvalidMarksException.class,()->service.createStudent(invalid));
        verifyNoInteractions(repository);
    }
}
