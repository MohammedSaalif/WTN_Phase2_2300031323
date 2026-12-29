package com.saalif.wtn.controller;
import com.saalif.wtn.model.Student;
import com.saalif.wtn.service.StudentService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;


@RestController @RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) {this.service=service;}

    @GetMapping
    public List<Student> getAllStudents() {return service.getAllStudents();}

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {return service.getStudentById(id);}

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {return service.createStudent(student);}

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,@RequestBody Student student) {return service.updateStudent(id,student);}

    @DeleteMapping("/{id}")
    public Map<String,Object> deleteStudent(@PathVariable Long id) {service.deleteStudent(id);return Map.of("message","Student deleted successfully","studentId",id);}

    @GetMapping("/department")
    public List<Student> byDepartment(@RequestParam String department) {return service.byDepartment(department);}

    @GetMapping("/name")
    public List<Student> byName(@RequestParam String name) {return service.byName(name);}

    @GetMapping("/marks")
    public List<Student> aboveMarks(@RequestParam double min) {return service.aboveMarks(min);}
}
