package com.saalif.wtn.realestate.visits;
import com.saalif.wtn.realestate.common.Identity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/visits")
public class VisitController {
   public record Input(@NotNull @Positive Long propertyId,@NotNull LocalDateTime scheduledAt){}
   public record Status(@NotBlank String status){}
   private final VisitService service;
   public VisitController(VisitService service){this.service=service;}
   @PostMapping @ResponseStatus(HttpStatus.CREATED) Visit create(@Valid @RequestBody Input in,@AuthenticationPrincipal Jwt jwt){return service.create(in.propertyId(),in.scheduledAt(),jwt);}
   @GetMapping List<Visit> list(@AuthenticationPrincipal Jwt jwt){return service.list(jwt);}
   @PatchMapping("/{id}/status") Visit status(@PathVariable long id,@Valid @RequestBody Status status,@AuthenticationPrincipal Jwt jwt){return service.status(id,status.status(),jwt);}
   @GetMapping("/circuit") Map<String,String> circuit(@AuthenticationPrincipal Jwt jwt){Identity.require(jwt,"AGENT","ADMIN");return Map.of("state",service.circuitState());}
}
