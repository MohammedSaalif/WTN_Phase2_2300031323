package com.saalif.wtn.realestate.properties;
import com.saalif.wtn.realestate.common.*;
import org.junit.jupiter.api.*;
import org.springframework.security.oauth2.jwt.Jwt;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class OwnershipTest {
  @Test void anotherAgentCannotEditListing(){
     var repo=mock(PropertyRepository.class);var p=new Property();p.id=1L;p.agentId=2L;
     when(repo.findById(1L)).thenReturn(Optional.of(p));
     var service=new PropertyService(repo,mock(DealRepository.class),mock(Events.class),"uploads");
     Jwt jwt=Jwt.withTokenValue("test").header("alg","HS256").subject("3").claim("role","AGENT").build();
     assertEquals(403,assertThrows(ApiException.class,()->service.status(1L,"SOLD",jwt)).status().value());
  }
}
