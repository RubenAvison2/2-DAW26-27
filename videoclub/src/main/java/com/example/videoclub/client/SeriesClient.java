package com.example.videoclub.client;


import com.example.videoclub.model.SerieDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@Component
public class SeriesClient {

    private final RestClient client;

    public SeriesClient(RestClient seriesClient) {
        this.client = seriesClient;
    }


    public SerieDto crear(SerieDto dto) {
        return client.post()
                .uri("/api/series")
                .contentType(MediaType.APPLICATION_JSON)
                .body(dto)
                .retrieve()
                .body(SerieDto.class);
    }


    public List<SerieDto> listar(Boolean visto) {
        return client.get()
                .uri(uri -> uri.path("/api/series")
                        .queryParamIfPresent("visto", Optional.ofNullable(visto))
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<SerieDto>>() {});
    }


    public Optional<SerieDto> marcarVisto(Long id) {
        return client.patch()
                .uri("/api/serie/{id}/visto", id)
                .exchange((request, response) -> {
                    if (response.getStatusCode().isSameCodeAs(HttpStatus.NOT_FOUND)) {
                        return Optional.<SerieDto>empty();
                    }
                    if (response.getStatusCode().isError()) {
                        throw new IllegalStateException(
                                "Error al marcar como vista: " + response.getStatusCode());
                    }
                    return Optional.ofNullable(response.bodyTo(SerieDto.class));
                });
    }


    public boolean borrar(Long id) {
        return client.delete()
                .uri("/api/serie/{id}", id)
                .exchange((request, response) -> {
                    if (response.getStatusCode().isSameCodeAs(HttpStatus.NOT_FOUND)) {
                        return false;
                    }
                    if (response.getStatusCode().isError()) {
                        throw new IllegalStateException(
                                "Error al borrar: " + response.getStatusCode());
                    }
                    return true;
                });
    }
}