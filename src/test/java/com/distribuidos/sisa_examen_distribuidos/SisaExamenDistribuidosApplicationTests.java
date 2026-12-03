package com.distribuidos.sisa_examen_distribuidos;

import com.distribuidos.sisa_examen_distribuidos.dto.RequestDTO;
import com.distribuidos.sisa_examen_distribuidos.dto.ResponseDTO;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.server.servlet.context.ServletWebServerApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.HttpClientErrorException;
import static org.junit.jupiter.api.Assertions.*;

class SisaExamenDistribuidosApplicationTests {
    @Test
    void entradaConsultaProcesadorPorHttp() {
        try (var procesador = new SpringApplicationBuilder(SisaExamenDistribuidosApplication.class)
                .profiles("procesador").run("--server.port=0")) {
            int puertoProcesador = ((ServletWebServerApplicationContext) procesador).getWebServer().getPort();
            try (var entrada = new SpringApplicationBuilder(SisaExamenDistribuidosApplication.class)
                    .profiles("entrada").run("--server.port=0",
                            "--procesador.url=http://localhost:" + puertoProcesador)) {
                int puertoEntrada = ((ServletWebServerApplicationContext) entrada).getWebServer().getPort();
                var cliente = RestClient.create("http://localhost:" + puertoEntrada);
                verificar(cliente, 3, "4", "12");
                verificar(cliente, 5, "2.50", "12.50");
                verificar(cliente, 0, "4", "0");
                var invalida = assertThrows(HttpClientErrorException.class, () ->
                        cliente.post().uri("/api/request").contentType(MediaType.APPLICATION_JSON)
                                .body(new RequestDTO(-1, new BigDecimal("4"))).retrieve().toBodilessEntity());
                assertEquals(400, invalida.getStatusCode().value());
                // El perfil de entrada no publica el endpoint del procesador.
                var rutaInterna = assertThrows(HttpClientErrorException.class, () ->
                        cliente.post().uri("/api/subtotal").contentType(MediaType.APPLICATION_JSON)
                                .body(new RequestDTO(3, new BigDecimal("4"))).retrieve().toBodilessEntity());
                assertEquals(404, rutaInterna.getStatusCode().value());
                procesador.close();
                var noDisponible = assertThrows(org.springframework.web.client.HttpServerErrorException.class, () ->
                        cliente.post().uri("/api/request").contentType(MediaType.APPLICATION_JSON)
                                .body(new RequestDTO(3, new BigDecimal("4"))).retrieve().toBodilessEntity());
                assertEquals(502, noDisponible.getStatusCode().value());
            }
        }
    }

    private void verificar(RestClient cliente, int cantidad, String precio, String subtotal) {
        var respuesta = cliente.post().uri("/api/request").contentType(MediaType.APPLICATION_JSON)
                .body(new RequestDTO(cantidad, new BigDecimal(precio)))
                .retrieve().body(ResponseDTO.class);
        assertNotNull(respuesta);
        assertEquals(0, new BigDecimal(subtotal).compareTo(respuesta.subtotal()));
    }
}
