package com.ligazo.ligazoserver.controller.auth;

import com.ligazo.ligazoserver.exception.auth.KeycloakException;
import com.ligazo.ligazoserver.exception.auth.UserAlreadyExistsException;
import com.ligazo.ligazoserver.service.auth.PasswordChangeService;
import com.ligazo.ligazoserver.service.auth.RegistrationService;
import com.ligazo.ligazoserver.transport.auth.CreateUserDto;
import com.ligazo.ligazoserver.transport.auth.PasswordChangeLinkRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final RegistrationService registrationService;
    private final PasswordChangeService passwordChangeService;

    @PostMapping("/users")
    @ResponseStatus(CREATED)
    public void createUser(@RequestBody @Valid CreateUserDto createUserDto) throws KeycloakException, UserAlreadyExistsException {
        registrationService.registerUser(createUserDto.getEmail(), createUserDto.getPassword(), createUserDto.getFirstLastName());
    }

    @PostMapping("/passwords/links")
    @ResponseStatus(CREATED)
    public void requestPasswordChangeLink(@RequestBody @Valid PasswordChangeLinkRequestDto dto) {
        passwordChangeService.sendLink(dto.getEmail());
    }
}
