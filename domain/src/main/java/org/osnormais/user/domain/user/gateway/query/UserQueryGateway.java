package org.osnormais.user.domain.user.gateway.query;

import java.util.Optional;

import org.osnormais.user.domain.user.User;
import org.osnormais.user.domain.user.UserID;

public interface UserQueryGateway {

    Optional<User> findById(UserID id);

}
