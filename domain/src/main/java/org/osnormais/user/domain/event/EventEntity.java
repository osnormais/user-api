package org.osnormais.user.domain.event;

import org.osnormais.user.domain.Entity;

public record EventEntity(String type, String id) {

    public static EventEntity of(final Entity<?> entity) {
        return new EventEntity(entity.getClass().getSimpleName(), entity.getId().getStringValue());
    }

}
