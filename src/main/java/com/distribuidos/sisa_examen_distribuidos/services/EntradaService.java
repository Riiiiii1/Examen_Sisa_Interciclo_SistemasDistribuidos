package com.distribuidos.sisa_examen_distribuidos.services;

import com.distribuidos.sisa_examen_distribuidos.dto.RequestDTO;
import com.distribuidos.sisa_examen_distribuidos.dto.ResponseDTO;
import java.net.http.HttpClient;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Service
@Profile("entrada")
public class EntradaService {
    private final RestClient procesador;

    public EntradaService(@Value("${procesador.url}") String procesadorUrl) {
        var httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3)).build();
        var factory = new JdkClientHttpRequestFactory(httpClient);
        factory.setReadTimeout(Duration.ofSeconds(5));
        procesador = RestClient.builder().baseUrl(procesadorUrl).requestFactory(factory).build();
    }

    public ResponseDTO crearRequest(RequestDTO request) {
        try {
            ResponseDTO respuesta = procesador.post().uri("/api/subtotal")
                    .contentType(MediaType.APPLICATION_JSON).body(request)
                    .retrieve().body(ResponseDTO.class);
            if (respuesta == null || respuesta.subtotal() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Respuesta vacía del procesador");
            }
            return respuesta;
        } catch (RestClientException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "No se pudo consultar al procesador", ex);
        }
    }
}
