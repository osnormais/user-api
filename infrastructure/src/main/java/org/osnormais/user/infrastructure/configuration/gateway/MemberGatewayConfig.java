package org.osnormais.user.infrastructure.configuration.gateway;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.osnormais.user.domain.user.gateway.command.UserCommandGateway;
import org.osnormais.user.domain.user.gateway.query.UserQueryGateway;
import org.osnormais.user.infrastructure.external.keycloak.mapper.KeycloakUserMapper;
import org.osnormais.user.infrastructure.external.keycloak.service.KeycloakUserService;
import org.osnormais.user.infrastructure.user.DefaultUserGateway;
import org.osnormais.user.infrastructure.user.persistence.UserJpaRepository;

@Configuration
public class MemberGatewayConfig {

    @Bean
    DefaultUserGateway defaultUserGateway(
            final UserJpaRepository userJpaRepository,
            final KeycloakUserMapper keycloakUserMapper,
            @Qualifier("keycloakUserServiceClientCredentials") final KeycloakUserService clientKeycloakUserService) {
        return new DefaultUserGateway(
                userJpaRepository,
                keycloakUserMapper,
                clientKeycloakUserService);
    }

    @Bean
    UserCommandGateway userCommandGateway(final DefaultUserGateway defaultUserGateway) {
        return defaultUserGateway;
    }

    @Bean
    UserQueryGateway userQueryGateway(final DefaultUserGateway defaultUserGateway) {
        return defaultUserGateway;
    }

}
