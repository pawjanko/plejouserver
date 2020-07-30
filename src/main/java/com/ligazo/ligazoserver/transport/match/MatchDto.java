package com.ligazo.ligazoserver.transport.match;

import com.ligazo.ligazoserver.transport.Location;
import com.ligazo.ligazoserver.transport.Price;
import com.ligazo.ligazoserver.transport.User;
import lombok.Value;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

@Value
public class MatchDto {
    UUID id;
    User host;
    Set<User> participants;
    OffsetDateTime startDate;
    OffsetDateTime endDate;
    Location location;
    Price price;
    Integer spots;
    String level;
}
