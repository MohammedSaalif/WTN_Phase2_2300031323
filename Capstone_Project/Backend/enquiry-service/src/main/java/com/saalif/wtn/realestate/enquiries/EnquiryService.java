package com.saalif.wtn.realestate.enquiries;
import com.saalif.wtn.realestate.common.*;
import java.util.*;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class EnquiryService {
  private final EnquiryRepository repository;private final PropertyLookup properties;private final Events events;
  public EnquiryService(EnquiryRepository repository,PropertyLookup properties,Events events){this.repository=repository;this.properties=properties;this.events=events;}
  @Transactional public Enquiry create(long propertyId,String message,Jwt jwt){
      Identity.require(jwt,"CUSTOMER");var property=properties.available(propertyId);
      if(property.agentId()==Identity.id(jwt))throw ApiException.bad("You cannot enquire about your own listing.");
      var e=repository.saveAndFlush(new Enquiry(propertyId,Identity.id(jwt),property.agentId(),message.strip()));
      publish(e,e.agentId,"New enquiry for "+property.title());return e;
  }
  public List<Enquiry> list(Jwt jwt){
      return switch(Identity.role(jwt)){
          case "ADMIN"->repository.findAll();
          case "AGENT"->repository.findByAgentIdOrderByIdDesc(Identity.id(jwt));
          case "CUSTOMER"->repository.findByCustomerIdOrderByIdDesc(Identity.id(jwt));
          default->throw ApiException.forbidden();
      };
  }
  @Transactional public Enquiry status(long id,String status,Jwt jwt){
      Enquiry e=repository.findById(id).orElseThrow(()->ApiException.notFound("Enquiry not found"));
      String target=status.toUpperCase(Locale.ROOT);
      if(!Set.of("RESPONDED","CLOSED").contains(target))throw ApiException.bad("Invalid enquiry status");
      if("CUSTOMER".equals(Identity.role(jwt))){Identity.ownOrAdmin(jwt,e.customerId);if(!target.equals("CLOSED"))throw ApiException.forbidden();}
      else {Identity.require(jwt,"AGENT","ADMIN");Identity.ownOrAdmin(jwt,e.agentId);}
      if(target.equals(e.status))return e;
      if(e.status.equals("CLOSED"))throw ApiException.conflict("Enquiry is closed");
      e.status=target;repository.saveAndFlush(e);
      long recipient=Identity.role(jwt).equals("CUSTOMER")?e.agentId:e.customerId;
      publish(e,recipient,"Enquiry #"+e.id+" is "+target.toLowerCase(Locale.ROOT));return e;
  }
  private void publish(Enquiry e,long recipient,String message){
      events.send("enquiry-events",String.valueOf(e.id),EventMessage.create("ENQUIRY_"+e.status,List.of(recipient),message,
      Map.of("id",e.id,"propertyId",e.propertyId,"customerId",e.customerId,"agentId",e.agentId,"status",e.status)));
  }
  public String circuitState(){return properties.state();}
}
