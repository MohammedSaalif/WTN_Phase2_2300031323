package com.saalif.wtn.service;
import com.saalif.wtn.model.Student;
import com.saalif.wtn.repository.StudentRepository;
import com.saalif.wtn.exception.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) {this.repository=repository;}
    public List<Student> getAllStudents() {return repository.findAll();}
    public Student getStudentById(Long id) {return repository.findById(id).orElseThrow(()->new StudentNotFoundException(id));}
    public Student createStudent(Student student) {
        validate(student,null);
        student.setStudentId(null);
        return repository.save(student);
    }
    @Transactional
    public Student updateStudent(Long id, Student updated) {
        Student current=getStudentById(id);
        validate(updated,id);
        current.setStudentName(updated.getStudentName());
        current.setDepartment(updated.getDepartment());
        current.setEmail(updated.getEmail());
        current.setMarks(updated.getMarks());
        return repository.save(current);
    }
    public void deleteStudent(Long id) {getStudentById(id);repository.deleteById(id);}
    public List<Student> byDepartment(String department) {return repository.findByDepartment(department);}
    public List<Student> byName(String name) {return repository.findByStudentName(name);}
    public List<Student> aboveMarks(double marks) {return repository.findByMarksGreaterThan(marks);}

    private void validate(Student student, Long existingId) {
        Double marks = student.getMarks();
        if (marks == null || !Double.isFinite(marks) || marks < 0 || marks > 100) throw new InvalidMarksException();
        repository.findByEmail(student.getEmail()).ifPresent(old -> {
            if (!old.getStudentId().equals(existingId)) throw new DuplicateStudentException(student.getEmail());
        });
    }
}
