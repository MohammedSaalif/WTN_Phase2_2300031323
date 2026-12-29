package com.saalif.wtn.repository;

import com.saalif.wtn.model.Student;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

/**
 * In-memory student store for Day 01.
 * Database persistence with MySQL and Spring Data JPA is introduced in Day 02.
 */
@Repository
public class StudentRepository {

    private final Map<Long, Student> store = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public StudentRepository() {
        save(new Student(null, "Aarav Kulkarni", "CSE", "aarav.kulkarni@example.edu", 88.5));
        save(new Student(null, "Divya Reddy", "ECE", "divya.reddy@example.edu", 91.0));
        save(new Student(null, "Karthik Nair", "IT", "karthik.nair@example.edu", 79.5));
        save(new Student(null, "Meera Iyer", "CSE", "meera.iyer@example.edu", 94.0));
    }

    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Student save(Student student) {
        if (student.getStudentId() == null) {
            student.setStudentId(idGenerator.incrementAndGet());
        } else {
            idGenerator.updateAndGet(current -> Math.max(current, student.getStudentId()));
        }
        store.put(student.getStudentId(), student);
        return student;
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    public void deleteById(Long id) {
        store.remove(id);
    }
}
