package com.app.trivel_bakend.persistence;

import com.app.trivel_bakend.domain.dto.UbicacionPublicaDto;
import com.app.trivel_bakend.domain.repository.UbicacionRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Guarda la última posición de cada bus EN MEMORIA (se borra al reiniciar el servidor).
 * Cuando haya PostgreSQL: crear entity/, crud/ y mapper/ como en platzi-play
 * y otra clase que implemente UbicacionRepository. El resto no cambia.
 */
@Repository
public class UbicacionMemoriaRepository implements UbicacionRepository {

    // busId → última ubicación (ConcurrentHashMap: varios pilotos escriben a la vez)
    private final Map<String, UbicacionPublicaDto> ultimas = new ConcurrentHashMap<>();

    @Override
    public List<UbicacionPublicaDto> getAll() {
        return new ArrayList<>(ultimas.values());
    }

    @Override
    public void save(UbicacionPublicaDto ubicacion) {
        ultimas.put(ubicacion.busId(), ubicacion);
    }

    @Override
    public void delete(String busId) {
        ultimas.remove(busId);
    }
}
