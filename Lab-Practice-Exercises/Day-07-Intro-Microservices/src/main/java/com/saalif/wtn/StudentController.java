package com.saalif.wtn;
        import java.util.List;
        import org.springframework.web.bind.annotation.*;
        import org.springframework.http.HttpStatus;
        @RestController @RequestMapping("/students")
        public class StudentController {
          private final ManagementService service;
          public StudentController(ManagementService service){this.service=service;}
          @GetMapping public List<Student> all(){return service.students();}
          @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@RequestBody Student data){return service.addStudent(data);}
        }
