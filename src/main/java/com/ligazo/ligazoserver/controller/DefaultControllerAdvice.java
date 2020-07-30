package com.ligazo.ligazoserver.controller;

import com.ligazo.ligazoserver.transport.ApiExceptionDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@RestControllerAdvice
@Slf4j
public class DefaultControllerAdvice {

    @ExceptionHandler({Exception.class})
    @ResponseStatus(INTERNAL_SERVER_ERROR)
    public ApiExceptionDto handleKeycloakException(Exception ex) {
        log.error(ex.getMessage());
        return new ApiExceptionDto("internal-server-error");
    }

    @ExceptionHandler({MethodArgumentNotValidException.class})
    @Order(Ordered.HIGHEST_PRECEDENCE)
    @ResponseStatus(BAD_REQUEST)
    public ApiExceptionDto handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        log.error(ex.getMessage());
        return new ApiExceptionDto("validation-failed");
    }
}
