package com.ligazo.ligazoserver.transport.matchdetails;

import com.ligazo.ligazoserver.transport.Participant;
import lombok.Value;

import java.time.OffsetDateTime;

@Value
public class Discussion {
    Participant author;
    OffsetDateTime dateTime;
    String message;
}
