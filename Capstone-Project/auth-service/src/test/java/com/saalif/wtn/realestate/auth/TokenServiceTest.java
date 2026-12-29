package com.saalif.wtn.realestate.auth;
import java.nio.charset.StandardCharsets;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import static org.junit.jupiter.api.Assertions.*;
class TokenServiceTest {
    @Test void realJwtSignatureAndClaimsVerify(){
        String unitTestKey="synthetic-test-key-only-32-bytes-minimum";
        var account=new Account("Demo","demo@example.test","hash","AGENT","AGENT");account.id=9L;
        String token=new TokenService(unitTestKey).issue(account);
        var decoder=NimbusJwtDecoder.withSecretKey(new SecretKeySpec(unitTestKey.getBytes(StandardCharsets.UTF_8),"HmacSHA256")).macAlgorithm(MacAlgorithm.HS256).build();
        Jwt jwt=decoder.decode(token);
        assertEquals("9",jwt.getSubject());assertEquals("AGENT",jwt.getClaimAsString("role"));
        assertEquals("demo@example.test",jwt.getClaimAsString("email"));assertTrue(jwt.getExpiresAt().isAfter(jwt.getIssuedAt()));
    }
}
