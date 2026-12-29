package com.saalif.wtn;
    import java.util.List;
    import org.springframework.stereotype.Service;
    import org.springframework.http.HttpStatus;
    import org.springframework.web.server.ResponseStatusException;

    @Service
    public class StudentService {
      private final StudentRepository repository;

      public StudentService(StudentRepository repository){this.repository=repository;}
      public List<Student> getAll(){return repository.findAll();}
      public Student get(long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));}
      private void validate(Student value){ if(value.studentName()==null||value.studentName().isBlank()||value.department()==null||value.department().isBlank()||value.email()==null||!value.email().contains("@")||!Double.isFinite(value.marks())||value.marks()<0||value.marks()>100) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid student details"); }

      public Student create(Student value){validate(value); Student saved=repository.insert(value);  return saved;}
      public Student update(long id,Student value){get(id);validate(value);repository.update(id,value);return get(id);}
      public void delete(long id){if(!repository.delete(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found");}
    }
