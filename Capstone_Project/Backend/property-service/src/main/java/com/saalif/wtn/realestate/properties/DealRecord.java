package com.saalif.wtn.realestate.properties;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="deal_records")
public class DealRecord {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   public Long propertyId; public Long agentId;
   @Column(length=10) public String purpose;
   @Column(length=15) public String status;
   @Column(precision=15,scale=2) public BigDecimal price;
   public Instant changedAt;
   protected DealRecord(){}
   DealRecord(Property p){propertyId=p.id;agentId=p.agentId;purpose=p.purpose;status=p.status;price=p.price;changedAt=Instant.now();}
}
