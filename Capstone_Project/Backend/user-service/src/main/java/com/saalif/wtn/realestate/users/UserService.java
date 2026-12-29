package com.saalif.wtn.realestate.users;
import com.saalif.wtn.realestate.common.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service
public class UserService {
  private final UserRepository users;
  public UserService(UserRepository users){this.users=users;}
  @KafkaListener(topics="user-events")
  @Transactional public void receive(String json){
      var e=Events.decode(json);
      if(!e.kind().equals("USER_REGISTERED"))return;
      var d=e.data(); long id=((Number)d.get("id")).longValue();
      var profile=users.findById(id).orElseGet(UserProfile::new);
      profile.id=id; profile.name=(String)d.get("name"); profile.email=(String)d.get("email");
      profile.role=(String)d.get("role"); profile.ownerType=(String)d.get("ownerType");users.save(profile);
  }
  public UserProfile find(long id){
     return users.findById(id).orElseThrow(()->ApiException.unavailable("Profile synchronization is pending. Please retry."));
  }
  public List<UserProfile> all(){return users.findAll();}
}
