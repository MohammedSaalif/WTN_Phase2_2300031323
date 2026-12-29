package com.saalif.wtn;
    import java.util.List;
    import org.springframework.stereotype.Service;
    import org.springframework.http.HttpStatus;
    import org.springframework.web.server.ResponseStatusException;
    import org.springframework.transaction.annotation.Transactional;
    @Service
    public class StudentService {
      private final StudentRepository repository;
      private final StudentEventProducer producer;
      public StudentService(StudentRepository repository, StudentEventProducer producer){this.repository=repository;this.producer=producer;}
      public List<Student> getAll(){return repository.findAll();}
      public Student get(long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));}
      private void validate(Student value){ if(value.studentName()==null||value.studentName().isBlank()||value.department()==null||value.department().isBlank()||value.email()==null||!value.email().contains("@")||!Double.isFinite(value.marks())||value.marks()<0||value.marks()>100) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid student details"); }
      @Transactional
      public Student create(Student value){validate(value); Student saved=repository.insert(value); producer.publish(saved); return saved;}
      public Student update(long id,Student value){get(id);validate(value);repository.update(id,value);return get(id);}
      public void delete(long id){if(!repository.delete(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found");}
    }
