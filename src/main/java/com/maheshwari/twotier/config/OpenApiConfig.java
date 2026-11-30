package com.maheshwari.twotier.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Two-Tier Web Application REST API")
                        .version("1.0.0")
                        .description("Backend RESTful services developed with Java 17 and Spring Boot 3, deployed on AWS EC2 with MySQL database layer.")
                        .contact(new Contact()
                                .name("Maheshwari Rajput")
                                .email("m2002rajput@gmail.com")
                                .url("https://github.com/maheshwarirajputit2023-dot"))
                        .license(new License().name("Apache 2.0").url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Local Development Server"),
                        new Server().url("http://ec2-instance-ip:8080").description("AWS EC2 Production Server")
                ));
    }
}
