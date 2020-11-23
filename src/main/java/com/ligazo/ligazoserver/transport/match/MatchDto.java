package com.ligazo.ligazoserver.transport.match;

import com.ligazo.ligazoserver.transport.*;
import lombok.Value;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

@Value
public class MatchDto {
    UUID id;
    Host host;
    Set<Participant> participants;
    OffsetDateTime startDate;
    OffsetDateTime endDate;
    Location location;
    Price price;
    Integer spots;
    String level;
}
