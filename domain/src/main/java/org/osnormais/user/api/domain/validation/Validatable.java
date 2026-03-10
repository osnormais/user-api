package org.osnormais.user.api.domain.validation;

import org.osnormais.user.api.domain.validation.handler.ValidationHandler;

@FunctionalInterface
public interface Validatable {

    void validate(ValidationHandler handler);

}
