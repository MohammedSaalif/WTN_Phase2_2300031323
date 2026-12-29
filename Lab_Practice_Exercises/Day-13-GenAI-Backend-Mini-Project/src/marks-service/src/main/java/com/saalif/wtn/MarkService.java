package com.saalif.wtn;
    import java.util.List;
    import org.springframework.stereotype.Service;
    import org.springframework.http.HttpStatus;
    import org.springframework.web.server.ResponseStatusException;

    @Service
    public class MarkService {
      private final MarkRepository repository;

      public MarkService(MarkRepository repository){this.repository=repository;}
      public List<Mark> getAll(){return repository.findAll();}
      public Mark get(long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Mark not found"));}
      private void validate(Mark value){ if(value.studentId()<=0||value.courseId()<=0||!Double.isFinite(value.marks())||value.marks()<0||value.marks()>100) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid mark details"); }

      public Mark create(Mark value){validate(value); Mark saved=repository.insert(value);  return saved;}
      public Mark update(long id,Mark value){get(id);validate(value);repository.update(id,value);return get(id);}
      public void delete(long id){if(!repository.delete(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Mark not found");}
    }
