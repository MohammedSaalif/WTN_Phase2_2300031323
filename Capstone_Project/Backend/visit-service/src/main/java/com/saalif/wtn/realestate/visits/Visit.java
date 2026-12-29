package com.saalif.wtn.realestate.visits;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="visits",uniqueConstraints=@UniqueConstraint(name="uq_agent_slot",columnNames="slot_key"))
public class Visit {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   @Column(nullable=false) public Long propertyId;
   @Column(nullable=false) public Long customerId;
   @Column(nullable=false) public Long agentId;
   @Column(nullable=false) public LocalDateTime scheduledAt;
   @Column(nullable=false,length=20) public String status="REQUESTED";
   @Column(name="slot_key",length=100) private String slotKey;
   protected Visit(){}
   Visit(long property,long customer,long agent,LocalDateTime time){
      propertyId=property;customerId=customer;agentId=agent;scheduledAt=time;
      slotKey=agent+"|"+time;
   }
   void cancel(){status="CANCELLED";slotKey=null;}
}
