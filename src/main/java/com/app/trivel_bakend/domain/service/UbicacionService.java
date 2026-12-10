package com.app.trivel_bakend.domain.service;

import com.app.trivel_bakend.domain.dto.BusFueraDto;
import com.app.trivel_bakend.domain.dto.UbicacionDto;
import com.app.trivel_bakend.domain.dto.UbicacionPublicaDto;
import com.app.trivel_bakend.domain.repository.UbicacionRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UbicacionService {
    private final UbicacionRepository ubicacionRepository;
    // Avisa "se movió un bus" a quien escuche (PasajerosHandler) sin depender de él
    private final ApplicationEventPublisher eventos;

    public UbicacionService(UbicacionRepository ubicacionRepository, ApplicationEventPublisher eventos) {
        this.ubicacionRepository = ubicacionRepository;
        this.eventos = eventos;
    }

    public List<UbicacionPublicaDto> getAll() {
        return ubicacionRepository.getAll();
    }

    /** Llega una ubicación del piloto: se guarda y se avisa a los pasajeros. */
    public void recibir(UbicacionDto dto) {
        if (dto.busId() == null || dto.linea() == null || dto.lat() == null || dto.lng() == null) {
            return; // mensaje incompleto: se ignora
        }
        UbicacionPublicaDto publica = new UbicacionPublicaDto(
                dto.busId(),
                dto.linea(),
                dto.lat(),
                dto.lng(),
                dto.rumbo() == null ? 0f : dto.rumbo()
        );
        ubicacionRepository.save(publica);
        eventos.publishEvent(publica);
    }

    /** El piloto se desconectó: se borra su bus y se avisa a los pasajeros. */
    public void quitar(String busId) {
        ubicacionRepository.delete(busId);
        eventos.publishEvent(new BusFueraDto(busId, true));
    }
}
