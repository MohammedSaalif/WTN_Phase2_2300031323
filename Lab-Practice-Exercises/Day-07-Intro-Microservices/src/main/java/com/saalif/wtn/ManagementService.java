package com.saalif.wtn;
    import java.util.*;
    import java.util.concurrent.ConcurrentHashMap;
    import java.util.concurrent.atomic.AtomicLong;
    import org.springframework.stereotype.Service;
    import org.springframework.web.server.ResponseStatusException;
    import org.springframework.http.HttpStatus;
    @Service
    public class ManagementService {
      private final Map<Long,Department> departments=new ConcurrentHashMap<>();
      private final Map<Long,Student> students=new ConcurrentHashMap<>();
      private final Map<Long,Course> courses=new ConcurrentHashMap<>();
      private final Map<Long,Mark> marks=new ConcurrentHashMap<>();
      private final AtomicLong departmentIds=new AtomicLong(),studentIds=new AtomicLong(),courseIds=new AtomicLong(),markIds=new AtomicLong();
      public ManagementService(){
        addDepartment(new Department(0L,"Computer Science"));
        addStudent(new Student(0L,"Amina Rao","Computer Science","amina@example.edu",81));
        addCourse(new Course(0L,"Java Fundamentals",1));
        addMark(new Mark(0L,1,1,81));
      }
      public List<Department> departments(){return List.copyOf(departments.values());}
      public List<Student> students(){return List.copyOf(students.values());}
      public List<Course> courses(){return List.copyOf(courses.values());}
      public List<Mark> marks(){return List.copyOf(marks.values());}
      private void require(boolean condition,String reason){if(!condition)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,reason);}
      public Department addDepartment(Department d){
        require(d.departmentName()!=null&&!d.departmentName().isBlank(),"Department name required");
        Department saved=new Department(departmentIds.incrementAndGet(),d.departmentName());departments.put(saved.departmentId(),saved);return saved;
      }
      public Student addStudent(Student s){
        require(s.studentName()!=null&&!s.studentName().isBlank(),"Student name required");
        require(departments.values().stream().anyMatch(d->d.departmentName().equals(s.department())),"Unknown department");
        require(s.marks()>=0&&s.marks()<=100,"Marks must be 0-100");
        Student saved=new Student(studentIds.incrementAndGet(),s.studentName(),s.department(),s.email(),s.marks());students.put(saved.studentId(),saved);return saved;
      }
      public Course addCourse(Course c){
        require(departments.containsKey(c.departmentId()),"Unknown department");
        require(c.courseName()!=null&&!c.courseName().isBlank(),"Course name required");
        Course saved=new Course(courseIds.incrementAndGet(),c.courseName(),c.departmentId());courses.put(saved.courseId(),saved);return saved;
      }
      public Mark addMark(Mark m){
        require(students.containsKey(m.studentId())&&courses.containsKey(m.courseId()),"Unknown student or course");
        require(m.marks()>=0&&m.marks()<=100,"Marks must be 0-100");
        Mark saved=new Mark(markIds.incrementAndGet(),m.studentId(),m.courseId(),m.marks());marks.put(saved.markId(),saved);return saved;
      }
    }
