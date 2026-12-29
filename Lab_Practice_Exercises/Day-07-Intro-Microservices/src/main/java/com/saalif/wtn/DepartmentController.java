package com.saalif.wtn;
        import java.util.List;
        import org.springframework.web.bind.annotation.*;
        import org.springframework.http.HttpStatus;
        @RestController @RequestMapping("/departments")
        public class DepartmentController {
          private final ManagementService service;
          public DepartmentController(ManagementService service){this.service=service;}
          @GetMapping public List<Department> all(){return service.departments();}
          @PostMapping @ResponseStatus(HttpStatus.CREATED) public Department create(@RequestBody Department data){return service.addDepartment(data);}
        }
