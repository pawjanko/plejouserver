package com.ligazo.ligazoserver.client.auth;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.ws.rs.core.Response;
import java.util.List;
import java.util.Map;

import static java.util.Map.entry;


@Service
public class KeycloakClient {

    private final RealmResource plejouClient;

    public KeycloakClient(
            @Value("${keycloak.serverUrl}") String serverUrl,
            @Value("${keycloak.masterRealm}") String masterRealm,
            @Value("${keycloak.username}") String username,
            @Value("${keycloak.password}") String password,
            @Value("${keycloak.clientId}") String clientId,
            @Value("${keycloak.plejouRealm}") String plejouRealm
    ) {
        Keycloak keycloak = Keycloak.getInstance(
                serverUrl,
                masterRealm,
                username,
                password,
                clientId);

        plejouClient = keycloak.realm(plejouRealm);
    }

    public Response registerUser(String email, String password, String firstLastName) {
        return plejouClient
                .users()
                .create(prepareUser(email, password, firstLastName));
    }

    public void changeUserPassword(String email, String password) {
        UserRepresentation user = plejouClient
                .users()
                .search(email) // TODO later without search
                .get(0); // TODO error hanlding

        user.setCredentials(List.of(prepareCredentials(password)));

        plejouClient.users().delete(user.getId()); // TODO error hanlding
        plejouClient.users().create(user); // TODO error hanlding
    }

    private UserRepresentation prepareUser(String email, String password, String firstLastName) {
        UserRepresentation user = new UserRepresentation();
        user.setUsername(email);
        user.setEmail(email);
        user.setAttributes(Map.ofEntries(
                entry("firstLastName", List.of(firstLastName))
        ));
        user.setEnabled(true);
        user.setCredentials(List.of(prepareCredentials(password)));
        return user;
    }

    private CredentialRepresentation prepareCredentials(String password) {
        CredentialRepresentation credentials = new CredentialRepresentation();
        credentials.setValue(password);
        credentials.setType("password");
        credentials.setTemporary(false);
        return credentials;
    }
}
