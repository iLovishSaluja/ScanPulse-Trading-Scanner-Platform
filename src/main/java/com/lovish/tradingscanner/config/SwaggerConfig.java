package com.lovish.tradingscanner.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Trading Scanner API")
                        .version("1.0")
                        .description("Backend APIs for Trading Scanner Platform")
                        .contact(new Contact()
                                .name("Lavish")
                                .email("your-email@example.com")));
    }
}