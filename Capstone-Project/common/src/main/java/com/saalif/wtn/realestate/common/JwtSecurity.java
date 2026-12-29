package com.saalif.wtn.realestate.common;
import java.nio.charset.StandardCharsets;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
@Configuration
public class JwtSecurity {
    @Bean public JwtDecoder decoder(@Value("${app.jwt-secret}") String secret){
        byte[] key=secret.getBytes(StandardCharsets.UTF_8);
        if(key.length<32) throw new IllegalArgumentException("JWT_SECRET must be at least 32 bytes");
        return NimbusJwtDecoder.withSecretKey(new SecretKeySpec(key,"HmacSHA256")).macAlgorithm(MacAlgorithm.HS256).build();
    }
    @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    @Bean SecurityFilterChain chain(HttpSecurity http)throws Exception{
      return http.csrf(AbstractHttpConfigurer::disable)
        .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(a->a.requestMatchers("/actuator/health","/v3/api-docs/**","/swagger-ui/**","/swagger-ui.html").permitAll()
         .requestMatchers(HttpMethod.POST,"/auth/register","/auth/login").permitAll()
         .requestMatchers(HttpMethod.GET,"/search","/search/**","/properties/{id}","/properties/{id}/images/{filename}").permitAll()
         .anyRequest().authenticated())
        .oauth2ResourceServer(o->o.jwt(j->{}))
        .build();
    }
}
