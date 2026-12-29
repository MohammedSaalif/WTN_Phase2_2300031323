package com.saalif.wtn.realestate.notifications;
import com.saalif.wtn.realestate.common.*;
import java.util.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.oauth2.jwt.Jwt;
@Service
public class NotificationService {
   private final NotificationRepository repository;
   public NotificationService(NotificationRepository repository){this.repository=repository;}
   @KafkaListener(topics={"user-events","enquiry-events","visit-events"})
   @Transactional public void receive(String json){
      var event=Events.decode(json);
      if(event.recipients()==null||event.message()==null||event.message().isBlank())return;
      for(long id:new HashSet<>(event.recipients())){
         if(!repository.existsByEventIdAndUserId(event.eventId(),id))
            repository.save(new Notification(event.eventId(),id,event.message().substring(0,Math.min(300,event.message().length()))));
      }
   }
   public List<Notification> list(Jwt jwt){return repository.findByUserIdOrderByIdDesc(Identity.id(jwt));}
   @Transactional public Notification read(long id,Jwt jwt){
      var row=repository.findById(id).orElseThrow(()->ApiException.notFound("Notification not found"));
      if(row.userId!=Identity.id(jwt))throw ApiException.forbidden();
      row.read=true;return repository.save(row);
   }
}
