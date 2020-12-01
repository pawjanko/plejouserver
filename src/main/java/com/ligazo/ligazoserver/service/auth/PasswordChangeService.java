package com.ligazo.ligazoserver.service.auth;

import com.ligazo.ligazoserver.client.auth.KeycloakClient;
import com.ligazo.ligazoserver.domain.auth.PasswordChange;
import com.ligazo.ligazoserver.exception.auth.PasswordChangeNotFoundException;
import com.ligazo.ligazoserver.exception.auth.WrongChangePasswordTokenProvided;
import com.ligazo.ligazoserver.repository.auth.PasswordChangeRepository;
import com.ligazo.ligazoserver.service.MailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import static com.ligazo.ligazoserver.domain.auth.PasswordChange.newPasswordChange;
import static com.ligazo.ligazoserver.utils.CryptUtils.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class PasswordChangeService {

    private final MailService mailService;
    private final PasswordChangeRepository passwordChangeRepository;
    private final KeycloakClient keycloakClient;

    @Value("${expo.linkingPrefix}")
    private String linkingPrefix;

    public void changePassword(String email, String password) {
        keycloakClient.changeUserPassword(email, password);
    }

    public void sendLink(String email) {
        String token = generateToken();
        PasswordChange createdPasswordChange = passwordChangeRepository.save(
                newPasswordChange(email, brcyptHashToken(token)));
        // TODO check email in db
        mailService.sendMail(email, "Plejou change password", prepareLink(createdPasswordChange.getId(), token));
    }

    public void changePassword(long id, String password, String token) throws WrongChangePasswordTokenProvided, PasswordChangeNotFoundException {
        PasswordChange passwordChange = passwordChangeRepository.get(id);
        verifyHash(token, passwordChange.getTokenHash());

        keycloakClient.changeUserPassword(passwordChange.getEmail(), password);

        passwordChange.setActive(false);
        passwordChangeRepository.update(passwordChange);
    }

    private void verifyHash(String token, String tokenHash) throws WrongChangePasswordTokenProvided {
        if (!bcryptHashMatched(token, tokenHash)) {
            throw new WrongChangePasswordTokenProvided();
        }
    }

    private String prepareLink(long id, String token) {
        return linkingPrefix + "/passwordChange/" + id + "/" + token;
    }
}
