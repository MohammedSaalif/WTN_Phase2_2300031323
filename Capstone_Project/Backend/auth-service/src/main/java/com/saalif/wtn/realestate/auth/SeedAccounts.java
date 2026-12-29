package com.saalif.wtn.realestate.auth;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.*;
@Configuration
public class SeedAccounts {
   @Bean ApplicationRunner bootstrap(AuthService service,
     @Value("${ADMIN_EMAIL:}") String adminEmail,@Value("${ADMIN_PASSWORD:}") String adminPassword,
     @Value("${DEMO_AGENT_EMAIL:}") String agentEmail,@Value("${DEMO_AGENT_PASSWORD:}") String agentPassword){
      return args->{
        service.seed("Demo Administrator",adminEmail,adminPassword,"ADMIN",null);
        service.seed("Demo Vijayawada Agent",agentEmail,agentPassword,"AGENT","AGENT");
      };
   }
}
