package com.app.trivel_bakend.domain.dto;

/**
 * Lo que manda la app del piloto cada ~3 segundos por /ws/piloto.
 * Ejemplo: {"busId":"bus-1a2b","linea":"dorita","lat":14.55,"lng":-90.73,"rumbo":90,"velocidad":8.3,"hora":1765300000000}
 */
public record UbicacionDto(
        String busId,       // identificador del bus en esta ruta
        String linea,       // clave de la línea: "dorita", "esmeralda", "azul_antigua"...
        Double lat,
        Double lng,
        Float rumbo,        // grados desde el norte (0-360)
        Float velocidad,    // metros por segundo
        Long hora           // milisegundos desde 1970
) {
}
