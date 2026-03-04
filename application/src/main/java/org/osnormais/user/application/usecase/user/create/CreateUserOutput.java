package org.osnormais.user.application.usecase.user.create;

import java.util.UUID;

import org.osnormais.user.domain.user.User;

public record CreateUserOutput(UUID id) {

    public static CreateUserOutput from(final User user) {
        return new CreateUserOutput(user.getId().getValue());
    }

}
