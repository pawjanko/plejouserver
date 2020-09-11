package com.ligazo.ligazoserver.service.auth;

import com.ligazo.ligazoserver.client.auth.KeycloakAdmin;
import com.ligazo.ligazoserver.exception.auth.KeycloakException;
import com.ligazo.ligazoserver.exception.auth.UserAlreadyExistsException;
import com.ligazo.ligazoserver.service.MailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.ws.rs.core.Response;
import java.util.List;
import java.util.Map;

import static java.util.Map.entry;
import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.CREATED;

@Service
@RequiredArgsConstructor
@Slf4j
public class RegistrationService {
    private final KeycloakAdmin keycloakAdmin;
    private final MailService mailService;

    @Value("${keycloak.ligazoMobileRealm}")
    private String ligazoMobileRealm;

    public void registerUser(String email, String password, String firstLastName) throws UserAlreadyExistsException, KeycloakException {
        UserRepresentation user = prepareUser(email, password, firstLastName);

        Response response = keycloakAdmin.getClient()
                .realm(ligazoMobileRealm)
                .users()
                .create(user);

        handleKeycloakResponse(response, email);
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

    private void handleKeycloakResponse(Response response, String email) throws UserAlreadyExistsException, KeycloakException {
        if (CREATED.value() == getStatus(response)) {
            mailService.sendMail(email, "Account created!", "test"); // TODO extarct to separate service later on
        } else if (CONFLICT.value() == getStatus(response)) {
            log.warn("User {} already exists!", email);
            throw new UserAlreadyExistsException();
        } else if (CREATED.value() != getStatus(response)) {
            log.error("User {} creation failed!", email);
            throw new KeycloakException();
        }
    }

    private int getStatus(Response response) {
        return response.getStatus();
    }
}
