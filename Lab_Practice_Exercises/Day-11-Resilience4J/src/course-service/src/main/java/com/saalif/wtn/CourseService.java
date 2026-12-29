package com.saalif.wtn;
    import java.util.List;
    import org.springframework.stereotype.Service;
    import org.springframework.http.HttpStatus;
    import org.springframework.web.server.ResponseStatusException;

    @Service
    public class CourseService {
      private final CourseRepository repository;

      public CourseService(CourseRepository repository){this.repository=repository;}
      public List<Course> getAll(){return repository.findAll();}
      public Course get(long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Course not found"));}
      private void validate(Course value){ if(value.courseName()==null||value.courseName().isBlank()||value.credits()<1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid course details"); }

      public Course create(Course value){validate(value); Course saved=repository.insert(value);  return saved;}
      public Course update(long id,Course value){get(id);validate(value);repository.update(id,value);return get(id);}
      public void delete(long id){if(!repository.delete(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Course not found");}
    }
