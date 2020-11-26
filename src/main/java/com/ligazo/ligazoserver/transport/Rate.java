package com.ligazo.ligazoserver.transport;

import com.ligazo.ligazoserver.transport.user.User;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Rate {
    User giver;
    User receiver;
    RateValue value;
    LocalDate createdAt;
}
