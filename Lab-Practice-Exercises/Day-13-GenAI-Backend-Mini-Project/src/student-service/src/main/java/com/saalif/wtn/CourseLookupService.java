package com.saalif.wtn;
            import java.util.*;
            import java.time.Duration;
            import org.springframework.stereotype.Service;
            import io.github.resilience4j.circuitbreaker.*;
            @Service
            public class CourseLookupService {
              private final CourseClient client;
              private final CircuitBreaker breaker;
              public CourseLookupService(CourseClient client){
                this.client=client;
                CircuitBreakerConfig config=CircuitBreakerConfig.custom()
                    .slidingWindowSize(4).minimumNumberOfCalls(2).failureRateThreshold(50)
                    .waitDurationInOpenState(Duration.ofSeconds(10))
                    .permittedNumberOfCallsInHalfOpenState(2)
                    .automaticTransitionFromOpenToHalfOpenEnabled(true).build();
                breaker=CircuitBreakerRegistry.of(config).circuitBreaker("courseService");
              }
              public Map<String,Object> lookup(){
                try{
                  List<CourseClient.CourseView> courses=breaker.executeSupplier(client::getCourses);
                  return Map.of("available",true,"courses",courses,"state",breaker.getState().name());
                }catch(RuntimeException ex){
                  return fallback();
                }
              }
              private Map<String,Object> fallback(){
                return Map.of("available",false,"message","Course service is temporarily unavailable","courses",List.of(),"state",breaker.getState().name());
              }
              public String state(){return breaker.getState().name();}
            }
