package com.saalif.wtn.realestate.properties;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record PropertyInput(@NotBlank @Size(max=160) String title,
  @NotBlank @Size(max=2000) String description,
  @NotBlank @Size(max=80) String city,@NotBlank @Size(max=100) String locality,@NotBlank @Size(max=240) String address,
  @NotNull Double lat,
  @NotNull Double lng,
  @NotNull @Min(0) @Max(20) Integer bhk,
  @NotBlank String type,@NotBlank String purpose,@NotNull @DecimalMin("0.01") @Digits(integer=13,fraction=2) BigDecimal price) {}
