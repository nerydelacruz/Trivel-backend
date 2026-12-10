package com.app.trivel_bakend.web.websocket;

import com.app.trivel_bakend.domain.dto.BusFueraDto;
import com.app.trivel_bakend.domain.dto.UbicacionPublicaDto;
import com.app.trivel_bakend.domain.service.UbicacionService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.databind.json.JsonMapper;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/** SALIDA — /ws/pasajero: cada app de pasajero conectada recibe los buses en vivo. */
@Component
public class PasajerosHandler extends TextWebSocketHandler {
    private final UbicacionService ubicacionService;
    private final JsonMapper jsonMapper;

    // Todos los pasajeros conectados ahora mismo
    private final Set<WebSocketSession> conectados = ConcurrentHashMap.newKeySet();

    public PasajerosHandler(UbicacionService ubicacionService, JsonMapper jsonMapper) {
        this.ubicacionService = ubicacionService;
        this.jsonMapper = jsonMapper;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        conectados.add(session);
        // Al entrar, recibe de una vez los buses que ya están en el mapa
        ubicacionService.getAll().forEach(u -> enviar(session, u));
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        conectados.remove(session);
    }

    /** Un bus se movió (lo publica UbicacionService): se manda a todos. */
    @EventListener
    public void alMoverse(UbicacionPublicaDto ubicacion) {
        conectados.forEach(s -> enviar(s, ubicacion));
    }

    /** Un piloto se desconectó: todos quitan ese bus. */
    @EventListener
    public void alSalir(BusFueraDto fuera) {
        conectados.forEach(s -> enviar(s, fuera));
    }

    private void enviar(WebSocketSession session, Object mensaje) {
        try {
            if (!session.isOpen()) {
                conectados.remove(session);
                return;
            }
            String json = jsonMapper.writeValueAsString(mensaje);
            synchronized (session) { // una sesión no acepta dos envíos al mismo tiempo
                session.sendMessage(new TextMessage(json));
            }
        } catch (Exception e) {
            conectados.remove(session);
        }
    }
}
