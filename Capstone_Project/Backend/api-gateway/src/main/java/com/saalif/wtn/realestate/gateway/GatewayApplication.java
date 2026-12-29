package com.saalif.wtn.realestate.gateway;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class GatewayApplication {
    public static void main(String[] args) { SpringApplication.run(GatewayApplication.class,args); }
    @Bean
    RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
          .route("auth",r->r.path("/api/auth/**").filters(f->f.stripPrefix(1)).uri("lb://auth-service"))
          .route("users",r->r.path("/api/users/**").filters(f->f.stripPrefix(1)).uri("lb://user-service"))
          .route("properties",r->r.path("/api/properties","/api/properties/**").filters(f->f.stripPrefix(1)).uri("lb://property-service"))
          .route("search",r->r.path("/api/search","/api/search/**").filters(f->f.stripPrefix(1)).uri("lb://search-service"))
          .route("enquiries",r->r.path("/api/enquiries","/api/enquiries/**").filters(f->f.stripPrefix(1)).uri("lb://enquiry-service"))
          .route("visits",r->r.path("/api/visits","/api/visits/**").filters(f->f.stripPrefix(1)).uri("lb://visit-service"))
          .route("notifications",r->r.path("/api/notifications","/api/notifications/**").filters(f->f.stripPrefix(1)).uri("lb://notification-service"))
          .build();
    }
}
