package com.kshrd.eventticketsystem;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Crud with Spring Mybatis & Global Exception",
        version = "3.0",
        description = "Learning crud operation with mybatis annotation & Global Exception"
))
public class EventTicketSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventTicketSystemApplication.class, args);
    }

}
