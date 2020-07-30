package com.ligazo.ligazoserver.transport.matchdetails;

import com.ligazo.ligazoserver.transport.User;
import lombok.Value;

import java.time.OffsetDateTime;

@Value
public class Discussion {
    User author;
    OffsetDateTime dateTime;
    String message;
}
