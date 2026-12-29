package com.saalif.wtn.realestate.auth;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.http.MediaType;
import com.saalif.wtn.realestate.common.ApiErrors;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
class AuthControllerTest {
  @Test void invalidRegistrationIs400() throws Exception{
      AuthService service=mock(AuthService.class);
      var mvc=MockMvcBuilders.standaloneSetup(new AuthController(service)).setControllerAdvice(new ApiErrors()).build();
      mvc.perform(post("/auth/register").contentType(MediaType.APPLICATION_JSON)
         .content("""
             {"name":"","email":"invalid","password":"abc","role":"CUSTOMER"}
             """))
        .andExpect(status().isBadRequest());
      verifyNoInteractions(service);
  }
}
