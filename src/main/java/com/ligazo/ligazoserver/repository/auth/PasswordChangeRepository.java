package com.ligazo.ligazoserver.repository.auth;

import com.ligazo.ligazoserver.domain.auth.PasswordChange;
import com.ligazo.ligazoserver.exception.auth.PasswordChangeNotFoundException;

public interface PasswordChangeRepository {
    PasswordChange save(PasswordChange passwordChange);

    PasswordChange get(long id) throws PasswordChangeNotFoundException;

    void update(PasswordChange passwordChange);
}
