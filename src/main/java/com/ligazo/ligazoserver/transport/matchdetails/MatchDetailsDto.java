package com.ligazo.ligazoserver.transport.matchdetails;

import com.ligazo.ligazoserver.transport.Location;
import com.ligazo.ligazoserver.transport.Price;
import com.ligazo.ligazoserver.transport.User;
import lombok.Value;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Value
public class MatchDetailsDto {
    UUID id;
    User host;
    Set<User> participants;
    OffsetDateTime startDateTime;
    OffsetDateTime endDateTime;
    Location location;
    Price price;
    Integer spots;
    String level;
    String description;
    List<Discussion> discussions;
    List<ActivityEntry> activityEntries;
}
