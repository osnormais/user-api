package org.osnormais.user.api.domain;

import org.osnormais.user.api.domain.validation.ValidationHandler;

@FunctionalInterface
public interface Validatable {

    void validate(ValidationHandler handler);

}
