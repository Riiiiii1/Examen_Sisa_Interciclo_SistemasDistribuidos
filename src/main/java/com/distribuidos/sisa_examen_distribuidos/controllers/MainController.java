package com.distribuidos.sisa_examen_distribuidos.controllers;

import com.distribuidos.sisa_examen_distribuidos.dto.RequestDTO;
import com.distribuidos.sisa_examen_distribuidos.dto.ResponseDTO;
import com.distribuidos.sisa_examen_distribuidos.services.EntradaService;
import jakarta.validation.Valid;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

@RestController
@Profile("entrada")
@RequestMapping("/api")
public class MainController {
    private final EntradaService entradaService;

    public MainController(EntradaService entradaService) {
        this.entradaService = entradaService;
    }

    @PostMapping("/request")
    public ResponseDTO crear(@Valid @RequestBody RequestDTO request) {
        return entradaService.crearRequest(request);
    }
}
