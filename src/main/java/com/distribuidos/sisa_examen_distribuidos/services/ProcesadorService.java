package com.distribuidos.sisa_examen_distribuidos.services;

import com.distribuidos.sisa_examen_distribuidos.dto.RequestDTO;
import com.distribuidos.sisa_examen_distribuidos.dto.ResponseDTO;
import java.math.BigDecimal;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("procesador")
public class ProcesadorService {
    public ResponseDTO calcular(RequestDTO request) {
        return new ResponseDTO(request.precio().multiply(BigDecimal.valueOf(request.cantidad())));
    }
}
