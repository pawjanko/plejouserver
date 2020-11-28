package com.ligazo.ligazoserver.repository.auth;

import com.ligazo.ligazoserver.domain.auth.PasswordChange;
import com.ligazo.ligazoserver.exception.auth.PasswordChangeNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class PasswordChangeDummyRepository implements PasswordChangeRepository {

    private final List<PasswordChange> passwordChanges = new ArrayList<>();
    private long idSenitel = 0;

    @Override
    public PasswordChange save(PasswordChange toSave) {
        passwordChanges.stream()
                .filter(passwordChange -> passwordChange.getEmail().equals(toSave.getEmail()))
                .findAny()
                .ifPresent(passwordChanges::remove);

        toSave.setId(idSenitel++);
        passwordChanges.add(toSave);

        log.error(String.valueOf(passwordChanges.stream()
                .map(PasswordChange::toString)
                .reduce(String::concat))); // TODO

        return toSave;
    }

    @Override
    public PasswordChange get(long id) throws PasswordChangeNotFoundException {
        return passwordChanges.stream()
                .filter(passwordChange -> passwordChange.getId() == id && passwordChange.isActive())
                .findFirst()
                .orElseThrow(PasswordChangeNotFoundException::new);
    }

    @Override
    public void update(PasswordChange passwordChange) {
        // Do nothing in this implementation
    }
}
