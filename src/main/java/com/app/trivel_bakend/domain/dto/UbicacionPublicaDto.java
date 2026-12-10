package com.app.trivel_bakend.domain.dto;

/**
 * Lo que reciben los pasajeros por /ws/pasajero.
 * No lleva datos del piloto (regla de seguridad de Trivel).
 */
public record UbicacionPublicaDto(
        String busId,
        String linea,
        Double lat,
        Double lng,
        Float rumbo
) {
}
