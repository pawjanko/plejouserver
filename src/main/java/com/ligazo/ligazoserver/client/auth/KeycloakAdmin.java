package com.ligazo.ligazoserver.client.auth;

import org.keycloak.admin.client.Keycloak;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
public class KeycloakAdmin {

    private final Keycloak client;

    public KeycloakAdmin(
            @Value("${keycloak.serverUrl}") String serverUrl,
            @Value("${keycloak.realm}") String realm,
            @Value("${keycloak.username}") String username,
            @Value("${keycloak.password}") String password,
            @Value("${keycloak.clientId}") String clientId
    ) {
        client = Keycloak.getInstance(
                serverUrl,
                realm,
                username,
                password,
                clientId);
    }

    public Keycloak getClient() {
        return client;
    }
}
