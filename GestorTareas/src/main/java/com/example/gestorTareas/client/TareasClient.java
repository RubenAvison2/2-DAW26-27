package com.example.gestorTareas.client;

import com.example.gestorTareas.model.TareasDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@Component
public class TareasClient {

    private final RestClient client;

    public TareasClient(RestClient.Builder builder,
                        @Value("${servicios.tareas.url}") String url) {
        this.client = builder.baseUrl(url).build();
    }

    public List<TareasDTO> listar() {
        return client.get()
                .uri("/api/tareas")
                .retrieve()
                .body(new ParameterizedTypeReference<List<TareasDTO>>() {});
    }


    public TareasDTO crear(TareasDTO dto) {
        return client.post()
                .uri("/api/tareas")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .retrieve()
                .body(TareasDTO.class);
    }

    public Optional<TareasDTO> marcarCompletada(Long id, boolean valor) {
        return client.patch()
                .uri("/api/tareas/{id}/completada?valor={valor}", id, valor)
                .exchange((request, response) -> {
                    if (response.getStatusCode().isSameCodeAs(HttpStatus.NOT_FOUND)) {
                        return Optional.<TareasDTO>empty();
                    }
                    if (response.getStatusCode().isError()) {
                        throw new IllegalStateException("Error al actualizar: " + response.getStatusCode());
                    }
                    return Optional.ofNullable(response.bodyTo(TareasDTO.class));
                });
    }

    public boolean borrar(Long id) {
        return client.delete()
                .uri("/api/tareas/{id}", id)
                .exchange((request, response) -> {
                    if (response.getStatusCode().isSameCodeAs(HttpStatus.NOT_FOUND)) {
                        return false;
                    }
                    if (response.getStatusCode().isError()) {
                        throw new IllegalStateException("Error al borrar: " + response.getStatusCode());
                    }
                    return true;
                });
    }
    public TareasDTO obtener(Long id) {
        return client.get()
                .uri("/api/tareas/{id}", id)
                .retrieve()
                .body(TareasDTO.class);
    }
}