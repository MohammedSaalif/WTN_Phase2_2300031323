package com.saalif.wtn.model;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.LinkedHashSet;
import java.util.Set;
@Entity @Table(name="courses")
public class Course {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long courseId;
    @Column(nullable=false,unique=true) private String title;
    @ManyToMany(mappedBy="courses") @JsonIgnore private Set<Student> students=new LinkedHashSet<>();
    public Course(){}
    public Long getCourseId(){return courseId;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public Set<Student> getStudents(){return students;}
}
