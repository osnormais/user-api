package org.osnormais.user.api.domain;

import org.osnormais.user.api.domain.validation.Validatable;
import org.osnormais.user.api.domain.validation.handler.ValidationHandler;

public interface ValueObject extends Validatable {

    default void validate(ValidationHandler handler) {
    };

}
