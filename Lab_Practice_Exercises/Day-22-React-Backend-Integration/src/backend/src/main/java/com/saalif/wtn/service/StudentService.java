package com.saalif.wtn.service;

import com.saalif.wtn.exception.StudentNotFoundException;
import com.saalif.wtn.model.Student;
import com.saalif.wtn.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student createStudent(Student student) {
        student.setStudentId(null);
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student updatedDetails) {
        Student existing = getStudentById(id);
        existing.setStudentName(updatedDetails.getStudentName());
        existing.setDepartment(updatedDetails.getDepartment());
        existing.setEmail(updatedDetails.getEmail());
        existing.setMarks(updatedDetails.getMarks());
        return studentRepository.save(existing);
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }
}
