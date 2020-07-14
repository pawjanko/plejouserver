package com.ligazo.ligazoserver.controller;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.ligazo.ligazoserver.transport.Host;
import com.ligazo.ligazoserver.transport.Location;
import com.ligazo.ligazoserver.transport.MatchDto;
import com.ligazo.ligazoserver.transport.Participant;
import com.ligazo.ligazoserver.transport.Price;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class MatchController {

    @GetMapping("/matches")
    public Set<MatchDto> getAllMatches() {
        MatchDto match1 = new MatchDto(UUID.randomUUID(),
                new Host(UUID.randomUUID(), "participant 7"),
                new HashSet<>(Arrays.asList(
                        new Participant(UUID.randomUUID(), "participant 1"),
                        new Participant(UUID.randomUUID(), "participant 2"),
                        new Participant(UUID.randomUUID(), "participant 3"),
                        new Participant(UUID.randomUUID(), "participant 4"),
                        new Participant(UUID.randomUUID(), "participant 5"),
                        new Participant(UUID.randomUUID(), "participant 6"))),
                OffsetDateTime.now(),
                OffsetDateTime.now().plusDays(10),
                new Location("Breslau", "Jana Pawla", "2"),
                new Price(BigDecimal.TEN, "PLN"),
                10,
                "LOW");
        MatchDto match2 = new MatchDto(UUID.randomUUID(),
                new Host(UUID.randomUUID(), "participant 8"),
                new HashSet<>(Arrays.asList(
                        new Participant(UUID.randomUUID(), "participant 1"),
                        new Participant(UUID.randomUUID(), "participant 2"),
                        new Participant(UUID.randomUUID(), "participant 3"))),
                OffsetDateTime.now(),
                OffsetDateTime.now().plusDays(10),
                new Location("Breslau", "Wschodnia 32", "2"),
                new Price(BigDecimal.valueOf(12), "PLN"),
                10,
                "MEDIUM");
        return new HashSet<>(Arrays.asList(match1, match2));
    }
}
