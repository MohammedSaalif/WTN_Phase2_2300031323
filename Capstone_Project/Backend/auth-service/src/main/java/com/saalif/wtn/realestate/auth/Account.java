package com.saalif.wtn.realestate.auth;
import jakarta.persistence.*;
@Entity @Table(name="accounts")
public class Account {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   @Column(nullable=false,length=150) public String name;
   @Column(nullable=false,unique=true,length=180) public String email;
   @Column(nullable=false,length=100) public String passwordHash;
   @Column(nullable=false,length=20) public String role;
   @Column(length=20) public String ownerType;
   protected Account(){}
   Account(String name,String email,String hash,String role,String ownerType){
      this.name=name;this.email=email;this.passwordHash=hash;this.role=role;this.ownerType=ownerType;
   }
}
