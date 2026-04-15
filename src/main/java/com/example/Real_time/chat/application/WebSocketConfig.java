package com.example.Real_time.chat.application;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/chat").setAllowedOrigins("http://localhost:8080").withSockJS();
    }

    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // one who is subscribed for this url will get the message
        registry.enableSimpleBroker("/topic");
        // any message with this prefix process it
        registry.setApplicationDestinationPrefixes("/app");
    }
}
