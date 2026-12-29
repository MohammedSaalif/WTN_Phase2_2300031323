package com.saalif.wtn.realestate.auth;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
@Service
public class TokenService {
   private final byte[] key;
   public TokenService(@Value("${app.jwt-secret}") String secret){
      key=secret.getBytes(StandardCharsets.UTF_8);
      if(key.length<32)throw new IllegalArgumentException("JWT secret must be at least 32 bytes");
   }
   public String issue(Account a){
      try {
        Instant now=Instant.now();
        var claims=new JWTClaimsSet.Builder().subject(String.valueOf(a.id))
         .issueTime(Date.from(now)).expirationTime(Date.from(now.plusSeconds(3600)))
         .claim("role",a.role).claim("name",a.name).claim("email",a.email)
         .claim("ownerType",a.ownerType==null?"":a.ownerType).build();
        var jwt=new SignedJWT(new JWSHeader(JWSAlgorithm.HS256),claims);
        jwt.sign(new MACSigner(key));return jwt.serialize();
      } catch(JOSEException e){throw new IllegalStateException("Token creation failed",e);}
   }
}
