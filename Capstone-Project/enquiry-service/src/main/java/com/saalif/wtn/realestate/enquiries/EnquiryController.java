package com.saalif.wtn.realestate.enquiries;
import com.saalif.wtn.realestate.common.Identity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/enquiries")
public class EnquiryController {
   public record Input(@NotNull @Positive Long propertyId,@NotBlank @Size(max=1500) String message){}
   public record Status(@NotBlank String status){}
   private final EnquiryService service;
   public EnquiryController(EnquiryService service){this.service=service;}
   @PostMapping @ResponseStatus(HttpStatus.CREATED) Enquiry create(@Valid @RequestBody Input in,@AuthenticationPrincipal Jwt jwt){return service.create(in.propertyId(),in.message(),jwt);}
   @GetMapping List<Enquiry> list(@AuthenticationPrincipal Jwt jwt){return service.list(jwt);}
   @PatchMapping("/{id}/status") Enquiry status(@PathVariable long id,@Valid @RequestBody Status status,@AuthenticationPrincipal Jwt jwt){return service.status(id,status.status(),jwt);}
   @GetMapping("/circuit") Map<String,String> circuit(@AuthenticationPrincipal Jwt jwt){Identity.require(jwt,"AGENT","ADMIN");return Map.of("state",service.circuitState());}
}
