package org.osnormais.user.domain.user;

import org.osnormais.user.domain.ValueObject;

public record Email(String value) implements ValueObject {

    public static Email of(final String email) {
        return new Email(email);
    }

}
