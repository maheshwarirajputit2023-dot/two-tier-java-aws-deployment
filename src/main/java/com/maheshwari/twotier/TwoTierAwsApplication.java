package com.maheshwari.twotier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TwoTierAwsApplication {

    public static void main(String[] args) {
        SpringApplication.run(TwoTierAwsApplication.class, args);
        System.out.println("=======================================================");
        System.out.println("Two-Tier Java AWS Application Started Successfully!");
        System.out.println("Swagger UI: http://localhost:8080/swagger-ui.html");
        System.out.println("Health Check: http://localhost:8080/api/v1/health");
        System.out.println("=======================================================");
    }
}
