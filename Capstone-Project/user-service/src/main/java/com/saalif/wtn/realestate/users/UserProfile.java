package com.saalif.wtn.realestate.users;
import jakarta.persistence.*;
@Entity @Table(name="profiles")
public class UserProfile {
   @Id public Long id;
   @Column(nullable=false,length=150) public String name;
   @Column(nullable=false,unique=true,length=180) public String email;
   @Column(nullable=false,length=20) public String role;
   @Column(length=20) public String ownerType;
   protected UserProfile(){}
}
