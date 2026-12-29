package com.saalif.wtn.realestate.auth;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import static com.saalif.wtn.realestate.auth.AuthDtos.*;
@RestController @RequestMapping("/auth")
public class AuthController {
   private final AuthService service;
   public AuthController(AuthService service){this.service=service;}
   @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED)
   public Profile register(@Valid @RequestBody Register request){return service.register(request);}
   @PostMapping("/login") public LoginResult login(@Valid @RequestBody Login request){return service.login(request);}
}
