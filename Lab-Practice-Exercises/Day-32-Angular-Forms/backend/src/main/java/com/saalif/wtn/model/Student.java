package com.saalif.wtn.model;
import jakarta.persistence.*;


@Entity @Table(name="students")

public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)

    private Long studentId;
     @Column(nullable=false,length=100)
    private String studentName;
     @Column(nullable=false,length=50)
    private String department;
     @Column(nullable=false,length=150,unique=true)
    private String email;
     @Column(nullable=false)
    private Double marks;

    public Student() {}
    public Student(String studentName,String department,String email,Double marks) {
        this.studentName=studentName;this.department=department;this.email=email;this.marks=marks;
    }
    public Long getStudentId() {return studentId;}
    public void setStudentId(Long studentId) {this.studentId=studentId;}
    public String getStudentName() {return studentName;}
    public void setStudentName(String studentName) {this.studentName=studentName;}
    public String getDepartment() {return department;}
    public void setDepartment(String department) {this.department=department;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email=email;}
    public Double getMarks() {return marks;}
    public void setMarks(Double marks) {this.marks=marks;}
}
