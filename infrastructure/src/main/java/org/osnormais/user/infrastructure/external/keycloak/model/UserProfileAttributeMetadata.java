package org.osnormais.user.infrastructure.external.keycloak.model;

import java.util.Map;

public record UserProfileAttributeMetadata(
        String name,
        String displayName,
        Boolean required,
        Boolean readOnly,
        Map<String, Object> annotations,
        Map<String, Map<String, Object>> validators,
        String group,
        Boolean multivalued) {

}
