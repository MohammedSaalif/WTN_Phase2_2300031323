package com.saalif.wtn.realestate.properties;
import com.saalif.wtn.realestate.common.PropertyView;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
@RestController @RequestMapping("/properties")
public class PropertyController {
    public record Status(@NotBlank String status){}
    private final PropertyService service;
    public PropertyController(PropertyService service){this.service=service;}
    @GetMapping List<PropertyView> list(@AuthenticationPrincipal Jwt jwt){return service.list(jwt);}
    @GetMapping("/{id}") PropertyView detail(@PathVariable long id){return service.detail(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    PropertyView create(@Valid @RequestBody PropertyInput input,@AuthenticationPrincipal Jwt jwt){return service.create(input,jwt);}
    @PutMapping("/{id}") PropertyView update(@PathVariable long id,@Valid @RequestBody PropertyInput input,@AuthenticationPrincipal Jwt jwt){return service.update(id,input,jwt);}
    @PatchMapping("/{id}/status") PropertyView status(@PathVariable long id,@Valid @RequestBody Status status,@AuthenticationPrincipal Jwt jwt){return service.status(id,status.status(),jwt);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) void delete(@PathVariable long id,@AuthenticationPrincipal Jwt jwt){service.delete(id,jwt);}
    @PostMapping(value="/{id}/images",consumes=MediaType.MULTIPART_FORM_DATA_VALUE) @ResponseStatus(HttpStatus.CREATED)
    Map<String,String> upload(@PathVariable long id,@RequestParam("file") MultipartFile file,@AuthenticationPrincipal Jwt jwt){return Map.of("url",service.upload(id,file,jwt));}
    @GetMapping("/{id}/images/{filename}") ResponseEntity<Resource> image(@PathVariable long id,@PathVariable String filename){return service.image(id,filename);}
}
