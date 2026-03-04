package org.osnormais.user.infrastructure.user.event;

import org.springframework.stereotype.Component;

import org.osnormais.user.domain.event.EventHandler;
import org.osnormais.user.domain.user.event.UserCreatedEvent;
import org.osnormais.user.infrastructure.messaging.producer.MessageProducer;
import org.osnormais.user.infrastructure.user.message.UserCreatedMessage;
import org.osnormais.user.infrastructure.user.presenter.UserPresenter;

@Component
public class UserCreatedEventHandler extends EventHandler<UserCreatedEvent> {

    private final MessageProducer<UserCreatedMessage> messageProducer;

    public UserCreatedEventHandler(final MessageProducer<UserCreatedMessage> messageProducer) {
        super(UserCreatedEvent.eventKey());
        this.messageProducer = messageProducer;
    }

    @Override
    public void handle(final UserCreatedEvent event) {
        messageProducer.produce(UserPresenter.present(event));
    }

}
