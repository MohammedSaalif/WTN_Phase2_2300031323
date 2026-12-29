package com.saalif.wtn.realestate.auth;
import java.util.Optional;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.saalif.wtn.realestate.common.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static com.saalif.wtn.realestate.auth.AuthDtos.*;
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
  @Mock AccountRepository accounts;
  @Mock PasswordEncoder encoder;
  @Mock TokenService tokens;
  @Mock Events events;
  @InjectMocks AuthService service;
  @Test void administratorCannotSelfRegister(){
      var error=assertThrows(ApiException.class,()->service.register(new Register("Admin","test@example.test","demo1234","ADMIN",null)));
      assertEquals(400,error.status().value());verifyNoInteractions(accounts);
  }
  @Test void registrationHashesPasswordAndPublishes(){
      when(encoder.encode("demo1234")).thenReturn("hashed");
      when(accounts.saveAndFlush(any(Account.class))).thenAnswer(invocation->{Account a=invocation.getArgument(0);a.id=42L;return a;});
      var profile=service.register(new Register("Sample","TEST@EXAMPLE.TEST","demo1234","CUSTOMER",null));
      assertEquals("test@example.test",profile.email());assertEquals(42L,profile.id());
      verify(accounts).saveAndFlush(argThat(a->a.passwordHash.equals("hashed")&&a.role.equals("CUSTOMER")));
      verify(events).send(eq("user-events"),eq("42"),argThat(e->e.kind().equals("USER_REGISTERED")));
  }
  @Test void invalidLoginReturns401(){
      when(accounts.findByEmail("test@example.test")).thenReturn(Optional.empty());
      assertEquals(401,assertThrows(ApiException.class,()->service.login(new Login("test@example.test","wrong"))).status().value());
  }
  @Test void tokenUsesIssuedRole(){
      Account a=new Account("A","a@example.test","hash","AGENT","AGENT");a.id=7L;
      when(accounts.findByEmail(a.email)).thenReturn(Optional.of(a));when(encoder.matches("demo1234","hash")).thenReturn(true);when(tokens.issue(a)).thenReturn("signed-token");
      var result=service.login(new Login(a.email,"demo1234"));
      assertEquals("signed-token",result.token());assertEquals("AGENT",result.role());
  }
}
