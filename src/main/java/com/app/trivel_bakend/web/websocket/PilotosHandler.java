package com.app.trivel_bakend.web.websocket;

import com.app.trivel_bakend.domain.dto.UbicacionDto;
import com.app.trivel_bakend.domain.service.UbicacionService;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.databind.json.JsonMapper;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** ENTRADA — /ws/piloto: cada app de piloto conectada manda aquí su ubicación. */
@Component
public class PilotosHandler extends TextWebSocketHandler {
    private final UbicacionService ubicacionService;
    private final JsonMapper jsonMapper;

    // Qué bus maneja cada conexión, para quitarlo del mapa cuando se desconecte
    private final Map<String, String> busPorSesion = new ConcurrentHashMap<>();

    public PilotosHandler(UbicacionService ubicacionService, JsonMapper jsonMapper) {
        this.ubicacionService = ubicacionService;
        this.jsonMapper = jsonMapper;
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) {
        try {
            UbicacionDto dto = jsonMapper.readValue(message.getPayload(), UbicacionDto.class);
            if (dto.busId() != null) busPorSesion.put(session.getId(), dto.busId());
            ubicacionService.recibir(dto);
        } catch (Exception e) {
            System.out.println("⚠️ JSON inválido del piloto: " + message.getPayload());
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        String busId = busPorSesion.remove(session.getId());
        if (busId != null) ubicacionService.quitar(busId);
    }
}
