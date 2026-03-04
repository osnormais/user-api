package org.osnormais.user.domain;

import org.osnormais.user.domain.validation.ValidationHandler;

@FunctionalInterface
public interface Validatable {

    void validate(ValidationHandler handler);

}
