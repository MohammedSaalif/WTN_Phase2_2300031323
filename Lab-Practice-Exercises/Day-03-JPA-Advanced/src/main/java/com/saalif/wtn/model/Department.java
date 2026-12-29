package com.saalif.wtn.model;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.List;
@Entity @Table(name="departments")
public class Department {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long departmentId;
    @Column(nullable=false,unique=true) private String name;
    @OneToMany(mappedBy="department") @JsonIgnore private List<Student> students=new ArrayList<>();
    public Department(){}
    public Long getDepartmentId(){return departmentId;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public List<Student> getStudents(){return students;}
}
