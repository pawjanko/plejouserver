package com.ligazo.ligazoserver.transport.match;

import com.ligazo.ligazoserver.transport.Coordinates;
import com.ligazo.ligazoserver.transport.Price;
import lombok.Data;

import java.util.UUID;

@Data
public class MatchCreateDto {
    UUID id;
    String hostId;
    String locationName;
    Coordinates coordinates;
    String date;
    String startTime;
    String endTime;
    Price price;
    Integer freeSpots;
    Integer maxSpots;
    ConfirmationKind confirmationKind;
    Level level;
    String description;

    public MatchCreateDto() {
        id = UUID.randomUUID();
    }
}