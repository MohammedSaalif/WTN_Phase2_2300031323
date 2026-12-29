package com.saalif.wtn;
import com.saalif.wtn.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class StudentApiIntegrationTest {
    @Autowired private MockMvc mockMvc;
    @Autowired private StudentRepository repository;
    @Test void listStudents() throws Exception {
        mockMvc.perform(get("/students")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());
    }
    @Test void createRetrieveUpdateDelete() throws Exception {
        String email="integration.student@example.test";
        String payload="""
            {"studentName":"Integration Student","department":"CSE","email":"integration.student@example.test","marks":84}
            """;
        mockMvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.studentName").value("Integration Student"));
        Long id=repository.findByEmail(email).orElseThrow().getStudentId();
        mockMvc.perform(get("/students/{id}",id)).andExpect(status().isOk()).andExpect(jsonPath("$.email").value(email));
        mockMvc.perform(put("/students/{id}",id).contentType(MediaType.APPLICATION_JSON).content(payload.replace("84","92")))
                .andExpect(status().isOk()).andExpect(jsonPath("$.marks").value(92.0));
        mockMvc.perform(delete("/students/{id}",id)).andExpect(status().isOk());
        mockMvc.perform(get("/students/{id}",id)).andExpect(status().isNotFound());
        assertTrue(repository.findById(id).isEmpty());
    }
    @Test void validationErrors() throws Exception {
        mockMvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON)
                .content("{\"studentName\":\"\",\"department\":\"ECE\",\"email\":\"invalid\",\"marks\":101}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.studentName").exists())
                .andExpect(jsonPath("$.errors.email").exists()).andExpect(jsonPath("$.errors.marks").exists());
    }
    @Test void missingStudent() throws Exception {
        mockMvc.perform(get("/students/99999999")).andExpect(status().isNotFound());
    }
}
