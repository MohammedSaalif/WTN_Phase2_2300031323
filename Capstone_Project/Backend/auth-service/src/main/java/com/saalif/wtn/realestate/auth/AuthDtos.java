package com.saalif.wtn.realestate.auth;
import jakarta.validation.constraints.*;
public final class AuthDtos {
  public record Register(@NotBlank @Size(max=150) String name,@NotBlank @Email @Size(max=180) String email,
    @NotBlank @Size(min=8,max=72) String password,@NotBlank String role,String ownerType){}
  public record Login(@NotBlank @Email String email,@NotBlank @Size(max=72) String password){}
  public record Profile(Long id,String name,String email,String role,String ownerType){}
  public record LoginResult(String token,Long id,String name,String email,String role,String ownerType){}
}
