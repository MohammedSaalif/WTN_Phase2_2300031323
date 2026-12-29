package com.saalif.wtn.realestate.visits;
import com.saalif.wtn.realestate.common.*;
import java.time.*;
import java.util.*;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class VisitService {
  private final VisitRepository repository;private final PropertyLookup properties;private final Events events;
  public VisitService(VisitRepository repository,PropertyLookup properties,Events events){this.repository=repository;this.properties=properties;this.events=events;}
  @Transactional public Visit create(long propertyId,LocalDateTime scheduledAt,Jwt jwt){
      Identity.require(jwt,"CUSTOMER");
      if(scheduledAt.isBefore(LocalDateTime.now(ZoneId.of("Asia/Kolkata"))))throw ApiException.bad("Choose a future visit time in India time.");
      // Book a 30-minute slot. Normalizing seconds prevents booking twice at different seconds.
      scheduledAt=scheduledAt.withSecond(0).withNano(0);
      if(scheduledAt.getMinute()!=0&&scheduledAt.getMinute()!=30)throw ApiException.bad("Choose a half-hour slot (:00 or :30).");
      var property=properties.available(propertyId);String key=property.agentId()+"|"+scheduledAt;
      if(repository.existsBySlotKey(key))throw ApiException.conflict("This agent's slot is already booked.");
      var v=repository.saveAndFlush(new Visit(propertyId,Identity.id(jwt),property.agentId(),scheduledAt));
      publish(v,v.agentId,"New site visit requested for "+property.title()+" at "+scheduledAt);return v;
  }
  public List<Visit> list(Jwt jwt){
      return switch(Identity.role(jwt)){
        case "ADMIN"->repository.findAll();
        case "AGENT"->repository.findByAgentIdOrderByScheduledAtAsc(Identity.id(jwt));
        case "CUSTOMER"->repository.findByCustomerIdOrderByScheduledAtAsc(Identity.id(jwt));
        default->throw ApiException.forbidden();
      };
  }
  @Transactional public Visit status(long id,String status,Jwt jwt){
      Visit visit=repository.findById(id).orElseThrow(()->ApiException.notFound("Visit not found"));
      String target=status.toUpperCase(Locale.ROOT);
      if(!Set.of("CONFIRMED","CANCELLED").contains(target))throw ApiException.bad("Invalid visit status");
      if("CUSTOMER".equals(Identity.role(jwt))){Identity.ownOrAdmin(jwt,visit.customerId);if(!target.equals("CANCELLED"))throw ApiException.forbidden();}
      else {Identity.require(jwt,"AGENT","ADMIN");Identity.ownOrAdmin(jwt,visit.agentId);}
      if(target.equals(visit.status))return visit;
      if(visit.status.equals("CANCELLED"))throw ApiException.conflict("Visit is cancelled");
      if(target.equals("CONFIRMED")){
          if(!visit.status.equals("REQUESTED"))throw ApiException.conflict("Only requested visits can be confirmed");
          properties.available(visit.propertyId);visit.status=target;
      }else visit.cancel();
      repository.saveAndFlush(visit);
      long recipient=Identity.role(jwt).equals("CUSTOMER")?visit.agentId:visit.customerId;
      publish(visit,recipient,"Site visit #"+visit.id+" "+target.toLowerCase(Locale.ROOT)+" for "+visit.scheduledAt);
      return visit;
  }
  private void publish(Visit v,long recipient,String text){
     events.send("visit-events",String.valueOf(v.id),EventMessage.create("VISIT_"+v.status,List.of(recipient),text,
      Map.of("id",v.id,"propertyId",v.propertyId,"customerId",v.customerId,"agentId",v.agentId,"scheduledAt",v.scheduledAt.toString(),"status",v.status)));
  }
  public String circuitState(){return properties.state();}
}
