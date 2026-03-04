package org.osnormais.user.domain;

import org.osnormais.user.domain.validation.ValidationHandler;

public interface ValueObject extends Validatable {

    default void validate(ValidationHandler handler) {
    };

}
