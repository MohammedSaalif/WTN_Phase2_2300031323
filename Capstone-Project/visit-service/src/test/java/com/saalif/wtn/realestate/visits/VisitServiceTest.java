package com.saalif.wtn.realestate.visits;
import java.time.*;
import java.math.BigDecimal;
import java.util.*;
import com.saalif.wtn.realestate.common.*;
import org.junit.jupiter.api.*;
import org.springframework.security.oauth2.jwt.Jwt;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class VisitServiceTest {
  private Jwt identity(long id,String role){
     return Jwt.withTokenValue("test-token").header("alg","HS256").subject(""+id).claim("role",role).build();
  }
  @Test void bookedAgentSlotCannotBeDuplicated(){
     var repository=mock(VisitRepository.class);var properties=mock(PropertyLookup.class);var events=mock(Events.class);
     var service=new VisitService(repository,properties,events);
     var time=LocalDateTime.now(ZoneId.of("Asia/Kolkata")).plusDays(2).withMinute(0).withSecond(0).withNano(0);
     when(properties.available(10)).thenReturn(new PropertyView(10L,2L,"Flat","Description","Vijayawada","Benz Circle","Address",16.5,80.6,2,"APARTMENT","RENT",new BigDecimal("15000"),"AVAILABLE",List.of()));
     when(repository.existsBySlotKey("2|"+time)).thenReturn(true);
     assertEquals(409,assertThrows(ApiException.class,()->service.create(10,time,identity(3,"CUSTOMER"))).status().value());
     verify(repository,never()).saveAndFlush(any(Visit.class));verifyNoInteractions(events);
  }
  @Test void customerCannotConfirmOwnVisit(){
     var repository=mock(VisitRepository.class);
     var service=new VisitService(repository,mock(PropertyLookup.class),mock(Events.class));
     Visit row=new Visit(10L,3L,2L,LocalDateTime.now().plusDays(2));row.id=5L;
     when(repository.findById(5L)).thenReturn(Optional.of(row));
     assertEquals(403,assertThrows(ApiException.class,()->service.status(5L,"CONFIRMED",identity(3,"CUSTOMER"))).status().value());
  }
}
