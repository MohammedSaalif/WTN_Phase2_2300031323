package com.saalif.wtn.config;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfiguration {
    @Bean
    OpenAPI studentApi() {
        return new OpenAPI().info(new Info().title("WTN Student Management API").version("1.0").description("Student CRUD, validation and finder endpoints."));
    }
}
