package com.app.trivel_bakend.web.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

/**
 * Las 2 puertas del GPS:
 *   ws://SERVIDOR:8080/ws/piloto    ← entran las ubicaciones
 *   ws://SERVIDOR:8080/ws/pasajero  → salen a todos los pasajeros
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {
    private final PilotosHandler pilotosHandler;
    private final PasajerosHandler pasajerosHandler;

    public WebSocketConfig(PilotosHandler pilotosHandler, PasajerosHandler pasajerosHandler) {
        this.pilotosHandler = pilotosHandler;
        this.pasajerosHandler = pasajerosHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(pilotosHandler, "/ws/piloto").setAllowedOrigins("*");
        registry.addHandler(pasajerosHandler, "/ws/pasajero").setAllowedOrigins("*");
    }
}
