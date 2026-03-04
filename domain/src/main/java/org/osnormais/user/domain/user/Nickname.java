package org.osnormais.user.domain.user;

import org.osnormais.user.domain.ValueObject;
import org.osnormais.user.domain.validation.ValidationError;
import org.osnormais.user.domain.validation.ValidationHandler;

public record Nickname(String value) implements ValueObject {

    private static final String NICKNAME_PATTERN = "^(?![._])(?!.*[._]{2})[A-Za-z0-9._]{3,20}$";

    public static Nickname of(final String nickname) {
        return new Nickname(nickname);
    }

    @Override
    public void validate(ValidationHandler aHandler) {

        if (value == null || value.isBlank()) {
            aHandler.append(ValidationError.with("'nickname' is required"));
            return;
        }

        if (!value.matches(NICKNAME_PATTERN))
            aHandler.append(ValidationError.with(
                    "'nickname' must be 3 to 20 characters long, only letters, digits, underscores, dots, and cannot start/end with or have consecutive special characters."));

    }

}
