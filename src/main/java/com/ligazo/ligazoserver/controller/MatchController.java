package com.ligazo.ligazoserver.controller;

import com.ligazo.ligazoserver.transport.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1")
public class MatchController {

    @GetMapping("/matches")
    public List<MatchDto> getAllMatches() {
        MatchDto match1 = new MatchDto(UUID.randomUUID(),
                new Host(UUID.randomUUID(), "participant 7"),
                new HashSet<>(Arrays.asList(
                        new Participant(UUID.randomUUID(), "participant 1"),
                        new Participant(UUID.randomUUID(), "participant 2"),
                        new Participant(UUID.randomUUID(), "participant 3"),
                        new Participant(UUID.randomUUID(), "participant 4"),
                        new Participant(UUID.randomUUID(), "participant 5"),
                        new Participant(UUID.randomUUID(), "participant 6"))),
                OffsetDateTime.now().plusDays(9),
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
                OffsetDateTime.now().plusHours(2),
                OffsetDateTime.now().plusHours(4),
                new Location("Breslau", "Wschodnia 32", "2"),
                new Price(BigDecimal.valueOf(12), "PLN"),
                10,
                "MEDIUM");
        MatchDto match3 = new MatchDto(UUID.randomUUID(),
                new Host(UUID.randomUUID(), "participant 8"),
                new HashSet<>(Arrays.asList(
                        new Participant(UUID.randomUUID(), "participant 1"),
                        new Participant(UUID.randomUUID(), "participant 2"),
                        new Participant(UUID.randomUUID(), "participant 3"),
                        new Participant(UUID.randomUUID(), "participant 4"))),
                OffsetDateTime.now().plusDays(1),
                OffsetDateTime.now().plusDays(2),
                new Location("Szydlowiec", "Nieznana 1", "5b"),
                null,
                15,
                "HIGH");
        return Arrays.asList(match1, match2, match3);
    }
}
