package com.app.trivel_bakend.domain.repository;

import com.app.trivel_bakend.domain.dto.UbicacionPublicaDto;

import java.util.List;

/** Dónde se guarda la última posición de cada bus. El dominio no sabe si es memoria o base de datos. */
public interface UbicacionRepository {
    List<UbicacionPublicaDto> getAll();
    void save(UbicacionPublicaDto ubicacion);
    void delete(String busId);
}
