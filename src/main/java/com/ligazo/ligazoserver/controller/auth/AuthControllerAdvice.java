package com.ligazo.ligazoserver.controller.auth;


import com.ligazo.ligazoserver.exception.auth.KeycloakException;
import com.ligazo.ligazoserver.exception.auth.UserAlreadyExistsException;
import com.ligazo.ligazoserver.transport.ApiExceptionDto;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.SERVICE_UNAVAILABLE;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class AuthControllerAdvice {

    @ExceptionHandler({KeycloakException.class})
    @ResponseStatus(SERVICE_UNAVAILABLE)
    public ApiExceptionDto handleKeycloakException() {
        return new ApiExceptionDto("auth-server-problem");
    }

    @ExceptionHandler({UserAlreadyExistsException.class})
    @ResponseStatus(CONFLICT)
    public ApiExceptionDto handleUserAlreadyExistsException() {
        return new ApiExceptionDto("user-already-exists");
    }
}
