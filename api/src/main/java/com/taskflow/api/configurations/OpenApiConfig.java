package com.taskflow.api.configurations;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${app.server.url}")
    private String serverUrl;

    @Bean
    public OpenAPI openAPI(){
        Server server = new Server();
        server.setUrl(serverUrl);
        server.setDescription("Development Server for TaskFlow API");

        Info info = new Info()
                .title("TaskFlow API")
                .description("Rest APIs for managing tasks in TaskFlow Application")
                .version("1.0.0");
        return new OpenAPI().info(info).servers(List.of(server));
    }
}
