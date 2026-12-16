package com.example.gestorTareas.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class TareasConfig {

    @Value("${servicios.tareas.url}")
    private String tareasUrl;

    @Bean
    public RestClient seriesRestClient(RestClient.Builder builder) {
        return builder.baseUrl(tareasUrl).build();
    }
}