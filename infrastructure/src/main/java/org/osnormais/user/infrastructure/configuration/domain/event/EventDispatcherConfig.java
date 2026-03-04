package org.osnormais.user.infrastructure.configuration.domain.event;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.osnormais.user.domain.event.EventDispatcher;
import org.osnormais.user.domain.event.EventHandler;

@Configuration
public class EventDispatcherConfig {

    @Bean
    EventDispatcher eventDispatcher(final List<EventHandler<?>> eventHandlers) {
        final var dispatcher = new EventDispatcher();
        eventHandlers.forEach(handler -> dispatcher.register(handler.eventKey(), handler));
        return dispatcher;
    }

}