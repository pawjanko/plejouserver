package com.ligazo.ligazoserver.service.auth;

import com.ligazo.ligazoserver.client.auth.KeycloakClient;
import com.ligazo.ligazoserver.exception.auth.KeycloakException;
import com.ligazo.ligazoserver.exception.auth.UserAlreadyExistsException;
import com.ligazo.ligazoserver.service.MailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.ws.rs.core.Response;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.CREATED;

@Service
@RequiredArgsConstructor
@Slf4j
public class RegistrationService { // TODO should be kecloak stuff here?
    private final KeycloakClient keycloakClient;
    private final MailService mailService;

    public void registerUser(String email, String password, String firstLastName) throws UserAlreadyExistsException, KeycloakException {
        Response response = keycloakClient.registerUser(email, password, firstLastName);
        handleKeycloakResponse(response, email);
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
