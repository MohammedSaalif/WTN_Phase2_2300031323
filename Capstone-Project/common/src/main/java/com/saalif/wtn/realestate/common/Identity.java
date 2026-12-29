package com.saalif.wtn.realestate.common;
import org.springframework.security.oauth2.jwt.Jwt;
public final class Identity {
    private Identity(){}
    public static long id(Jwt jwt){return Long.parseLong(jwt.getSubject());}
    public static String role(Jwt jwt){return jwt.getClaimAsString("role");}
    public static boolean admin(Jwt jwt){return "ADMIN".equals(role(jwt));}
    public static void require(Jwt jwt,String... allowed){
      for(String r:allowed) if(r.equals(role(jwt))) return;
      throw ApiException.forbidden();
    }
    public static void ownOrAdmin(Jwt jwt,long owner){if(!admin(jwt)&&id(jwt)!=owner) throw ApiException.forbidden();}
}
