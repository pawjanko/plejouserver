package com.ligazo.ligazoserver.transport.auth;

import lombok.Value;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

@Value
public class ChangePasswordDto {

    @NotEmpty
    @Email
    String email;

    @NotEmpty
    @Size(min = 8, max = 30)
    String password;
}
