package org.example.wikiapp;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@OpenAPIDefinition(
        info = @Info(
                title = "SCrapping Backend API",
                version = "1.0",
                description = "Scrapping layihəsi üçün qurulmuş Uİ"
        ))
@SpringBootApplication
public class WikiappApplication {

    public static void main(String[] args) {
        SpringApplication.run(WikiappApplication.class, args);
    }

}
