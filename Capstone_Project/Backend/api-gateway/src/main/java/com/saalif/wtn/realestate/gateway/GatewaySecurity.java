package com.saalif.wtn.realestate.gateway;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
@Configuration
public class GatewaySecurity {
    @Bean ReactiveJwtDecoder decoder(@Value("${app.jwt-secret}") String secret) {
        byte[] bytes=secret.getBytes(StandardCharsets.UTF_8);
        if(bytes.length<32) throw new IllegalArgumentException("JWT_SECRET must contain at least 32 bytes");
        return NimbusReactiveJwtDecoder.withSecretKey(new SecretKeySpec(bytes,"HmacSHA256")).macAlgorithm(MacAlgorithm.HS256).build();
    }
    @Bean SecurityWebFilterChain security(ServerHttpSecurity http,UrlBasedCorsConfigurationSource cors) {
        return http.csrf(ServerHttpSecurity.CsrfSpec::disable).cors(c->c.configurationSource(cors))
         .authorizeExchange(a->a.pathMatchers("/actuator/health").permitAll()
          .pathMatchers(HttpMethod.POST,"/api/auth/register","/api/auth/login").permitAll()
          .pathMatchers(HttpMethod.GET,"/api/search","/api/search/**","/api/properties/{id}","/api/properties/{id}/images/{filename}").permitAll()
          .anyExchange().authenticated())
         .oauth2ResourceServer(o->o.jwt(j->{})).build();
    }
    @Bean UrlBasedCorsConfigurationSource cors(@Value("${app.frontend-origin}") String origin) {
        List<String> origins = new java.util.ArrayList<>();
        for (String raw : origin.split(",")) {
            String trimmed = raw.trim();
            if (trimmed.isEmpty()) continue;
            origins.add(trimmed);
            if (trimmed.contains("://localhost")) origins.add(trimmed.replace("://localhost", "://127.0.0.1"));
            else if (trimmed.contains("://127.0.0.1")) origins.add(trimmed.replace("://127.0.0.1", "://localhost"));
        }
        CorsConfiguration config=new CorsConfiguration(); config.setAllowedOrigins(origins.stream().distinct().toList());
        config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","PATCH","OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization","Content-Type")); 
        UrlBasedCorsConfigurationSource source=new UrlBasedCorsConfigurationSource(); source.registerCorsConfiguration("/**",config); return source;
    }
}
