package org.osnormais.user.infrastructure.user.presenter;

import org.osnormais.user.domain.user.event.UserCreatedEvent;
import org.osnormais.user.infrastructure.event.presenter.EventPresenter;
import org.osnormais.user.infrastructure.user.message.UserCreatedMessage;

public interface UserPresenter {

    public static UserCreatedMessage present(final UserCreatedEvent event) {
        return new UserCreatedMessage(
                EventPresenter.present(event),
                new UserCreatedMessage.Data(event.getData().userId()));
    }

}
