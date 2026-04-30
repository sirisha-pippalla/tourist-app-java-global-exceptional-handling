package com.telusko;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info=
@Info(title = "Tourist API", version = "1.0", description = "API for managing tourists"),
servers= @Server (
        url="http://localhost:8585",
        description="This application is deployed on Local server"
))
public class TouristAppGlobalExceptionalHandlingApplication {

    public static void main(String[] args) {
        SpringApplication.run(TouristAppGlobalExceptionalHandlingApplication.class, args);
    }

}
