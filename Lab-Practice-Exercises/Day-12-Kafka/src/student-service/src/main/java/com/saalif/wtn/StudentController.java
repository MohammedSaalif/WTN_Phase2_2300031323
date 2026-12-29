package com.saalif.wtn;
    import java.util.List;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.http.HttpStatus;
    @RestController @RequestMapping("/students")
    public class StudentController {
      private final StudentService service;
      private final CourseLookupService lookup;
            public StudentController(StudentService service,CourseLookupService lookup){this.service=service;this.lookup=lookup;}
            @GetMapping("/{id}/courses") public java.util.Map<String,Object> courses(@PathVariable long id){service.get(id);return lookup.lookup();}
            @GetMapping("/circuit/state") public java.util.Map<String,String> state(){return java.util.Map.of("state",lookup.state());}
      @GetMapping public List<Student> all(){return service.getAll();}
      @GetMapping("/{id}") public Student get(@PathVariable long id){return service.get(id);}
      @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@RequestBody Student value){return service.create(value);}
      @PutMapping("/{id}") public Student update(@PathVariable long id,@RequestBody Student value){return service.update(id,value);}
      @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){service.delete(id);}
    }
