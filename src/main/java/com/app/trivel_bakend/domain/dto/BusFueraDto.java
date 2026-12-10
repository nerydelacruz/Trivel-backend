package com.app.trivel_bakend.domain.dto;

/**
 * Aviso a los pasajeros: el piloto cerró la app, hay que quitar su bus del mapa.
 * Ejemplo: {"busId":"bus-1a2b","fuera":true}
 */
public record BusFueraDto(
        String busId,
        Boolean fuera
) {
}
