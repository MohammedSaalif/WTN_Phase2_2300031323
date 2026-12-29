package com.saalif.wtn.realestate.notifications;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="notifications",uniqueConstraints=@UniqueConstraint(name="uq_event_user",columnNames={"event_id","user_id"}))
public class Notification {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
   @Column(name="event_id",nullable=false,length=50) private String eventId;
   @Column(name="user_id",nullable=false) public Long userId;
   @Column(nullable=false,length=300) public String message;
   @Column(nullable=false) public Instant createdAt=Instant.now();
   @Column(name="is_read",nullable=false) public boolean read=false;
   protected Notification(){}
   Notification(String eventId,long userId,String message){this.eventId=eventId;this.userId=userId;this.message=message;}
}
