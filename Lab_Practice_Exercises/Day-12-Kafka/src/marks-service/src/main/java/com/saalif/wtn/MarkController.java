package com.saalif.wtn;
    import java.util.List;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.http.HttpStatus;
    @RestController @RequestMapping("/marks")
    public class MarkController {
      private final MarkService service;
      private final StudentEventConsumer consumer;
        public MarkController(MarkService service,StudentEventConsumer consumer){this.service=service;this.consumer=consumer;}
        @GetMapping("/registrations") public java.util.List<StudentEvent> registrations(){return consumer.registrations();}
      @GetMapping public List<Mark> all(){return service.getAll();}
      @GetMapping("/{id}") public Mark get(@PathVariable long id){return service.get(id);}
      @PostMapping @ResponseStatus(HttpStatus.CREATED) public Mark create(@RequestBody Mark value){return service.create(value);}
      @PutMapping("/{id}") public Mark update(@PathVariable long id,@RequestBody Mark value){return service.update(id,value);}
      @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){service.delete(id);}
    }
