package com.saalif.wtn.repository;
import com.saalif.wtn.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface StudentRepository extends JpaRepository<Student,Long> {
    List<Student> findByDepartment_Name(String name);
    @Query("select s from Student s where lower(s.department.name)=lower(:department) and s.marks >= :min order by s.marks desc")
    List<Student> qualifiedStudents(@Param("department") String department,@Param("min") double min);
}
