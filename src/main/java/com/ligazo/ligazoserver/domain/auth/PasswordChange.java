package com.ligazo.ligazoserver.domain.auth;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class PasswordChange {
    private long id;
    private String email;
    private String tokenHash;
    private OffsetDateTime dateCreated;
    private boolean active;

    public static PasswordChange newPasswordChange(String email, String hashToken) {
        PasswordChange passwordChange = new PasswordChange();
        passwordChange.setEmail(email);
        passwordChange.setActive(true);
        passwordChange.setDateCreated(OffsetDateTime.now());
        passwordChange.setTokenHash(hashToken);

        return passwordChange;
    }
}
