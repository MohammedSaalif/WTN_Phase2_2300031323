package com.saalif.wtn.realestate.users;
import com.saalif.wtn.realestate.common.Identity;
import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/users")
public class UserController {
  private final UserService users;
  public UserController(UserService users){this.users=users;}
  @GetMapping("/me") UserProfile me(@AuthenticationPrincipal Jwt jwt){return users.find(Identity.id(jwt));}
  @GetMapping List<UserProfile> all(@AuthenticationPrincipal Jwt jwt){Identity.require(jwt,"ADMIN");return users.all();}
}
