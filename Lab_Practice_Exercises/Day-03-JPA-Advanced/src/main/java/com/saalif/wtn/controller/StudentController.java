package com.saalif.wtn.controller;
import com.saalif.wtn.dto.StudentRequest;
import com.saalif.wtn.model.*;
import com.saalif.wtn.service.StudentService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import java.util.*;
@RestController @RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){this.service=service;}
    @GetMapping public Map<String,Object> all(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,
        @RequestParam(defaultValue="studentName") String sortBy,@RequestParam(defaultValue="false") boolean descending) {
        Page<Student> result=service.page(page,size,sortBy,descending);
        return Map.of("content",result.getContent(),"page",result.getNumber(),"size",result.getSize(),"totalElements",result.getTotalElements(),"totalPages",result.getTotalPages());
    }
    @GetMapping("/{id}") public Student get(@PathVariable Long id){return service.get(id);}
    @GetMapping("/department") public List<Student> department(@RequestParam String department){return service.department(department);}
    @GetMapping("/qualified") public List<Student> qualified(@RequestParam String department,@RequestParam double min){return service.qualified(department,min);}
    @GetMapping("/departments") public List<Department> departments(){return service.departments();}
    @GetMapping("/courses") public List<Course> courses(){return service.courses();}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@RequestBody StudentRequest request){return service.create(request);}
    @PutMapping("/{id}") public Student update(@PathVariable Long id,@RequestBody StudentRequest request){return service.update(id,request);}
    @DeleteMapping("/{id}") public Map<String,Object> delete(@PathVariable Long id){service.delete(id);return Map.of("message","Student deleted successfully","studentId",id);}
    @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,String>> badRequest(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));}
}
