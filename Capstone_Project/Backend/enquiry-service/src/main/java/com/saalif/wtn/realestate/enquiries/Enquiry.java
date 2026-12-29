package com.saalif.wtn.realestate.enquiries;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="enquiries")
public class Enquiry {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   @Column(nullable=false) public Long propertyId;
   @Column(nullable=false) public Long customerId;
   @Column(nullable=false) public Long agentId;
   @Column(nullable=false,length=1500) public String message;
   @Column(nullable=false,length=20) public String status="OPEN";
   @Column(nullable=false) public Instant createdAt=Instant.now();
   protected Enquiry(){}
   Enquiry(long property,long customer,long agent,String message){propertyId=property;customerId=customer;agentId=agent;this.message=message;}
}
