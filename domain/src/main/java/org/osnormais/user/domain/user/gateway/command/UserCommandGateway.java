package org.osnormais.user.domain.user.gateway.command;

import org.osnormais.user.domain.user.PreUser;
import org.osnormais.user.domain.user.User;

public interface UserCommandGateway {

    User create(PreUser preUser);

}
