package com.saalif.wtn;
    import java.util.List;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.http.HttpStatus;
    @RestController @RequestMapping("/students")
    public class StudentController {
      private final StudentService service;
      public StudentController(StudentService service){this.service=service;}
      @GetMapping public List<Student> all(){return service.getAll();}
      @GetMapping("/{id}") public Student get(@PathVariable long id){return service.get(id);}
      @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@RequestBody Student value){return service.create(value);}
      @PutMapping("/{id}") public Student update(@PathVariable long id,@RequestBody Student value){return service.update(id,value);}
      @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){service.delete(id);}
    }
