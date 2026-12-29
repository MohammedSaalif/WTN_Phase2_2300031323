package com.saalif.wtn.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
@Entity @Table(name="students")
@Schema(description="Student record with assigned ID, name, department, email and marks")
public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Schema(description="Auto-generated student ID",accessMode=Schema.AccessMode.READ_ONLY,example="1")
    private Long studentId;
    @NotBlank(message="Student name cannot be empty") @Column(nullable=false,length=100)
    private String studentName;
    @NotBlank(message="Department must not be empty") @Column(nullable=false,length=50)
    private String department;
    @NotBlank(message="Email must not be empty") @Email(message="Email must be valid") @Column(nullable=false,length=150,unique=true)
    private String email;
    @NotNull @DecimalMin(value="0.0", message="Marks must be between 0 and 100") @DecimalMax(value="100.0", message="Marks must be between 0 and 100") @Column(nullable=false)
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
