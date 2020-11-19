package com.ligazo.ligazoserver.service.auth;

import com.ligazo.ligazoserver.service.MailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PasswordChangeService {

    private final MailService mailService;

    public void sendLink(String email) {
        mailService.sendMail(email, "Forgotten password", email); // TODO in progress
    }
}
