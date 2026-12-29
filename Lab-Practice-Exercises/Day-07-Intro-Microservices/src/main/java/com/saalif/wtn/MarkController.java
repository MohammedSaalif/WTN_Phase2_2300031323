package com.saalif.wtn;
        import java.util.List;
        import org.springframework.web.bind.annotation.*;
        import org.springframework.http.HttpStatus;
        @RestController @RequestMapping("/marks")
        public class MarkController {
          private final ManagementService service;
          public MarkController(ManagementService service){this.service=service;}
          @GetMapping public List<Mark> all(){return service.marks();}
          @PostMapping @ResponseStatus(HttpStatus.CREATED) public Mark create(@RequestBody Mark data){return service.addMark(data);}
        }
