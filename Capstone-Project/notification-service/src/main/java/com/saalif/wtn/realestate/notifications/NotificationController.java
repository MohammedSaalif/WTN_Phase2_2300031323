package com.saalif.wtn.realestate.notifications;
import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/notifications")
public class NotificationController {
   private final NotificationService service;
   public NotificationController(NotificationService service){this.service=service;}
   @GetMapping List<Notification> list(@AuthenticationPrincipal Jwt jwt){return service.list(jwt);}
   @PatchMapping("/{id}/read") Notification read(@PathVariable long id,@AuthenticationPrincipal Jwt jwt){return service.read(id,jwt);}
}
