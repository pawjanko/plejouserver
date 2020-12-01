package com.ligazo.ligazoserver.controller.auth;

import com.ligazo.ligazoserver.exception.auth.KeycloakException;
import com.ligazo.ligazoserver.exception.auth.PasswordChangeNotFoundException;
import com.ligazo.ligazoserver.exception.auth.UserAlreadyExistsException;
import com.ligazo.ligazoserver.exception.auth.WrongChangePasswordTokenProvided;
import com.ligazo.ligazoserver.service.auth.PasswordChangeService;
import com.ligazo.ligazoserver.service.auth.RegistrationService;
import com.ligazo.ligazoserver.transport.auth.ChangePasswordDto;
import com.ligazo.ligazoserver.transport.auth.ChangePasswordViaLinkDto;
import com.ligazo.ligazoserver.transport.auth.CreateUserDto;
import com.ligazo.ligazoserver.transport.auth.PasswordChangeLinkRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;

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

    @PostMapping("/passwords")
    @ResponseStatus(CREATED)
    public void changePasswordViaLink(@RequestBody @Valid ChangePasswordViaLinkDto dto) throws WrongChangePasswordTokenProvided, PasswordChangeNotFoundException {
        passwordChangeService.changePassword(dto.getId(), dto.getPassword(), dto.getToken());
    }

    @PutMapping("/passwords")
    @ResponseStatus(OK)
    public void changePassword(@RequestBody @Valid ChangePasswordDto dto) {
        passwordChangeService.changePassword(dto.getEmail(), dto.getPassword());
    }
}
