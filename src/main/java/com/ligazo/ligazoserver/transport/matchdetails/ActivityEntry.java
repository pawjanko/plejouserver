package com.ligazo.ligazoserver.transport.matchdetails;

import lombok.Value;

import java.time.OffsetDateTime;

@Value
public class ActivityEntry {
    OffsetDateTime dateTime;
    String description;
}
