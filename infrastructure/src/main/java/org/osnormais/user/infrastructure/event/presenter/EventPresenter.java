package org.osnormais.user.infrastructure.event.presenter;

import org.osnormais.user.domain.event.Event;
import org.osnormais.user.domain.event.EventEntity;
import org.osnormais.user.infrastructure.event.model.EventMessage;

public interface EventPresenter {

    public static EventMessage.Metadata present(final Event<?> event) {
        return new EventMessage.Metadata(
                event.getMetadata().domain(),
                event.getMetadata().entity(),
                event.getMetadata().action(),
                event.getMetadata().service(),
                event.getMetadata().version(),
                event.getMetadata().occurredAt(),
                event.getMetadata().relatedEntities()
                        .stream()
                        .map(EventPresenter::present)
                        .collect(java.util.stream.Collectors.toSet()));
    }

    private static EventMessage.EventEntity present(final EventEntity eventEntity) {
        return new EventMessage.EventEntity(eventEntity.type(), eventEntity.id());
    }

}
