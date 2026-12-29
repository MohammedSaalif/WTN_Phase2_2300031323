package com.saalif.wtn.model;
import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;
@Entity @Table(name="students")
public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long studentId;
    @Column(nullable=false,length=100) private String studentName;
    @Column(nullable=false,unique=true,length=150) private String email;
    @Column(nullable=false) private Double marks;
    @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="department_id",nullable=false) private Department department;
    @OneToOne(cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER,optional=false)
    @JoinColumn(name="address_id",nullable=false,unique=true) private Address address;
    @ManyToMany(fetch=FetchType.EAGER)
    @JoinTable(name="student_courses",joinColumns=@JoinColumn(name="student_id"),inverseJoinColumns=@JoinColumn(name="course_id"))
    private Set<Course> courses=new LinkedHashSet<>();
    public Student(){}
    public Long getStudentId(){return studentId;}
    public String getStudentName(){return studentName;} public void setStudentName(String name){studentName=name;}
    public String getEmail(){return email;} public void setEmail(String value){email=value;}
    public Double getMarks(){return marks;} public void setMarks(Double value){marks=value;}
    public Department getDepartment(){return department;} public void setDepartment(Department value){department=value;}
    public Address getAddress(){return address;} public void setAddress(Address value){address=value;}
    public Set<Course> getCourses(){return courses;} public void setCourses(Set<Course> value){courses=value;}
}
