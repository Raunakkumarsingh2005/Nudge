package com.nudge.transcriptionservice.config;

import jakarta.websocket.ClientEndpoint;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@ClientEndpoint
@Getter
@Setter
public class WebSocketConfig {

    @Value("${zoom.client.Id}")
    private String clientId;

    @Value("${zoom.client.secret}")
    private String clientSecret;

    @Bean
    public WebSocketClient webSocketClient() {
        return new StandardWebSocketClient();
    }
}
