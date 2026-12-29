package com.saalif.wtn.realestate.auth;
import com.saalif.wtn.realestate.common.*;
import java.util.*;
import java.nio.charset.StandardCharsets;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import static com.saalif.wtn.realestate.auth.AuthDtos.*;
@Service
public class AuthService {
  private final AccountRepository accounts; private final PasswordEncoder encoder;
  private final TokenService tokens; private final Events events;
  public AuthService(AccountRepository accounts,PasswordEncoder encoder,TokenService tokens,Events events){
      this.accounts=accounts;this.encoder=encoder;this.tokens=tokens;this.events=events;
  }
  @Transactional public Profile register(Register request){
      String role=request.role().toUpperCase(Locale.ROOT);
      if(!Set.of("CUSTOMER","AGENT").contains(role))
         throw ApiException.bad("Customers and agents only can self-register.");
      String type=role.equals("AGENT")?(request.ownerType()==null?"AGENT":request.ownerType().toUpperCase(Locale.ROOT)):null;
      if(type!=null&&!Set.of("AGENT","OWNER").contains(type))throw ApiException.bad("Invalid ownerType");
      return profile(create(request.name(),request.email(),request.password(),role,type));
  }
  public LoginResult login(Login request){
      var a=accounts.findByEmail(normalize(request.email())).orElseThrow(()->new ApiException(HttpStatus.UNAUTHORIZED,"Invalid email or password"));
      if(!encoder.matches(request.password(),a.passwordHash))throw new ApiException(HttpStatus.UNAUTHORIZED,"Invalid email or password");
      return new LoginResult(tokens.issue(a),a.id,a.name,a.email,a.role,a.ownerType);
  }
  @Transactional public void seed(String name,String email,String password,String role,String ownerType){
      if(email.isBlank()||password.isBlank())return;
      accounts.findByEmail(normalize(email)).ifPresentOrElse(a->{publish(a);},()->create(name,email,password,role,ownerType));
  }
  private Account create(String name,String email,String password,String role,String ownerType){
      email=normalize(email);
      if(password.getBytes(StandardCharsets.UTF_8).length>72||password.length()<8)throw ApiException.bad("Password must contain 8–72 UTF-8 bytes.");
      if(accounts.existsByEmail(email))throw ApiException.conflict("Email already registered");
      var a=accounts.saveAndFlush(new Account(name.strip(),email,encoder.encode(password),role,ownerType));
      publish(a);return a;
  }
  private void publish(Account a){
      Map<String,Object> data=new LinkedHashMap<>();
      data.put("id",a.id);data.put("name",a.name);data.put("email",a.email);data.put("role",a.role);
      data.put("ownerType",a.ownerType);
      events.send("user-events",String.valueOf(a.id),new EventMessage("user-"+a.id,"USER_REGISTERED",List.of(a.id),"Welcome "+a.name,data));
  }
  private static String normalize(String email){return email.strip().toLowerCase(Locale.ROOT);}
  private static Profile profile(Account a){return new Profile(a.id,a.name,a.email,a.role,a.ownerType);}
}
