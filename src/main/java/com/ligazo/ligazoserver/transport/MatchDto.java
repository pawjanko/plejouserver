package com.ligazo.ligazoserver.transport;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

import lombok.Value;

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
