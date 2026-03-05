package org.osnormais.user.api.domain;

import org.osnormais.user.api.domain.validation.ValidationHandler;

public interface ValueObject extends Validatable {

    default void validate(ValidationHandler handler) {
    };

}
