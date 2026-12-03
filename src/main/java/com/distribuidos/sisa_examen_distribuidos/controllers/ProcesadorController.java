package com.distribuidos.sisa_examen_distribuidos.controllers;

import com.distribuidos.sisa_examen_distribuidos.dto.RequestDTO;
import com.distribuidos.sisa_examen_distribuidos.dto.ResponseDTO;
import com.distribuidos.sisa_examen_distribuidos.services.ProcesadorService;
import jakarta.validation.Valid;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

@RestController
@Profile("procesador")
@RequestMapping("/api")
public class ProcesadorController {
    private final ProcesadorService procesador;

    public ProcesadorController(ProcesadorService procesador) {
        this.procesador = procesador;
    }

    @PostMapping("/subtotal")
    public ResponseDTO calcular(@Valid @RequestBody RequestDTO request) {
        return procesador.calcular(request);
    }
}
