package com.app.trivel_bakend.web.controller;

import com.app.trivel_bakend.domain.dto.UbicacionPublicaDto;
import com.app.trivel_bakend.domain.service.UbicacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Para probar en el navegador: http://localhost:8080/buses muestra la última posición de cada bus. */
@RestController
@RequestMapping("/buses")
public class UbicacionController {
    private final UbicacionService ubicacionService;

    public UbicacionController(UbicacionService ubicacionService) {
        this.ubicacionService = ubicacionService;
    }

    @GetMapping
    public ResponseEntity<List<UbicacionPublicaDto>> getAll() {
        return ResponseEntity.ok(this.ubicacionService.getAll());
    }
}
