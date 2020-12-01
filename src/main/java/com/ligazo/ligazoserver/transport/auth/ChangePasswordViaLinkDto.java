package com.ligazo.ligazoserver.transport.auth;

import lombok.Value;

import javax.validation.constraints.*;

@Value
public class ChangePasswordViaLinkDto {

    @NotNull
    @Min(0)
    @Max(Long.MAX_VALUE)
    long id;

    @NotEmpty
    String token;

    @NotEmpty
    @Size(min = 8, max = 30)
    String password;
}
