package com.pylearn.backend.config;

import com.pylearn.backend.websocket.PythonExecutionWebSocketHandler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.server.standard.ServletServerContainerFactoryBean;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final PythonExecutionWebSocketHandler pythonHandler;

    public WebSocketConfig(PythonExecutionWebSocketHandler pythonHandler) {
        this.pythonHandler = pythonHandler;
    }

    @Bean
    public ServletServerContainerFactoryBean pythonWebSocketContainer(
            @Value("${pylearn.websocket.max-text-message-size:524288}") int maxTextSize) {
        var container = new ServletServerContainerFactoryBean();
        container.setMaxTextMessageBufferSize(maxTextSize);
        return container;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(pythonHandler, "/ws")
                .setAllowedOriginPatterns(LocalBrowserOrigins.patterns());
    }
}
