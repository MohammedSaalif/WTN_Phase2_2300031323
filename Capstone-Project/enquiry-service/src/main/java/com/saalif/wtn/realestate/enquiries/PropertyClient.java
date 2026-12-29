package com.saalif.wtn.realestate.enquiries;
import com.saalif.wtn.realestate.common.PropertyView;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
@FeignClient(name="property-service")
public interface PropertyClient {
   @GetMapping("/properties/{id}") PropertyView detail(@PathVariable("id") long id);
}
