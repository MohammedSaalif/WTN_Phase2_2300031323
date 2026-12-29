package com.saalif.wtn;
        import java.util.List;
        import org.springframework.web.bind.annotation.*;
        import org.springframework.http.HttpStatus;
        @RestController @RequestMapping("/courses")
        public class CourseController {
          private final ManagementService service;
          public CourseController(ManagementService service){this.service=service;}
          @GetMapping public List<Course> all(){return service.courses();}
          @PostMapping @ResponseStatus(HttpStatus.CREATED) public Course create(@RequestBody Course data){return service.addCourse(data);}
        }
