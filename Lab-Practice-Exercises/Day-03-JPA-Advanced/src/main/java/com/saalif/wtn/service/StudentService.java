package com.saalif.wtn.service;
import com.saalif.wtn.model.*;
import com.saalif.wtn.repository.*;
import com.saalif.wtn.exception.StudentNotFoundException;
import com.saalif.wtn.dto.StudentRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.*;
import java.util.*;
@Service
public class StudentService {
    private final StudentRepository students;
    private final DepartmentRepository departments;
    private final CourseRepository courses;
    public StudentService(StudentRepository students, DepartmentRepository departments, CourseRepository courses) {
        this.students=students;this.departments=departments;this.courses=courses;
    }
    public Page<Student> page(int page,int size,String sortBy,boolean descending) {
        if(!Set.of("studentName","marks").contains(sortBy)) throw new IllegalArgumentException("Sort by studentName or marks.");
        if(page<0||size<1||size>100) throw new IllegalArgumentException("Page must be nonnegative and size 1–100.");
        Sort sort=Sort.by(descending?Sort.Direction.DESC:Sort.Direction.ASC,sortBy);
        return students.findAll(PageRequest.of(page,size,sort));
    }
    public Student get(Long id){return students.findById(id).orElseThrow(()->new StudentNotFoundException(id));}
    public List<Student> department(String name){return students.findByDepartment_Name(name);}
    public List<Student> qualified(String name,double min){return students.qualifiedStudents(name,min);}
    public List<Department> departments(){return departments.findAll();}
    public List<Course> courses(){return courses.findAll();}
    @Transactional
    public Student save(Student student,StudentRequest request) {
        Department department=departments.findById(request.departmentId()).orElseThrow(()->new IllegalArgumentException("Unknown department ID"));
        Set<Long> requested=new LinkedHashSet<>(request.courseIds()==null?List.of():request.courseIds());
        List<Course> selected=courses.findAllById(requested);
        if(selected.size()!=requested.size()) throw new IllegalArgumentException("Unknown course ID");
        student.setStudentName(request.studentName());student.setEmail(request.email());student.setMarks(request.marks());
        student.setDepartment(department);student.setAddress(new Address(request.city(),request.locality()));
        student.setCourses(new LinkedHashSet<>(selected));return students.save(student);
    }
    @Transactional public Student create(StudentRequest request){return save(new Student(),request);}
    @Transactional public Student update(Long id,StudentRequest request){return save(get(id),request);}
    public void delete(Long id){get(id);students.deleteById(id);}
}
