package com.saalif.wtn.realestate.enquiries;
import com.saalif.wtn.realestate.common.*;
import io.github.resilience4j.circuitbreaker.*;
import java.time.Duration;
import org.springframework.stereotype.Service;
@Service
public class PropertyLookup {
   private final PropertyClient client;
   private final CircuitBreaker circuit=CircuitBreaker.of("propertyLookup",CircuitBreakerConfig.custom()
     .slidingWindowSize(4).minimumNumberOfCalls(2).failureRateThreshold(50)
     .waitDurationInOpenState(Duration.ofSeconds(15)).permittedNumberOfCallsInHalfOpenState(2)
     .automaticTransitionFromOpenToHalfOpenEnabled(true).ignoreExceptions(ApiException.class).build());
   public PropertyLookup(PropertyClient client){this.client=client;}
   public PropertyView available(long id){
     try {
        var p=circuit.executeSupplier(()->{
           try {return client.detail(id);}
           catch(feign.FeignException.NotFound e){throw ApiException.notFound("Property not found");}
        });
        if(!"AVAILABLE".equals(p.status()))throw ApiException.conflict("Property is not available");
        return p;
     } catch(ApiException e){throw e;}
     catch(RuntimeException e){throw ApiException.unavailable("Property service unavailable; please retry after recovery.");}
   }
   public String state(){return circuit.getState().name();}
}
