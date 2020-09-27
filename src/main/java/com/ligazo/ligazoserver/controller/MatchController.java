package com.ligazo.ligazoserver.controller;

import com.ligazo.ligazoserver.transport.Location;
import com.ligazo.ligazoserver.transport.Price;
import com.ligazo.ligazoserver.transport.User;
import com.ligazo.ligazoserver.transport.match.MatchDto;
import com.ligazo.ligazoserver.transport.matchdetails.ActivityEntry;
import com.ligazo.ligazoserver.transport.matchdetails.Discussion;
import com.ligazo.ligazoserver.transport.matchdetails.MatchDetailsDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
                new User(UUID.randomUUID(), "participant 7"),
                new HashSet<>(Arrays.asList(
                        new User(UUID.randomUUID(), "participant 1"),
                        new User(UUID.randomUUID(), "participant 2"),
                        new User(UUID.randomUUID(), "participant 3"),
                        new User(UUID.randomUUID(), "participant 4"),
                        new User(UUID.randomUUID(), "participant 5"),
                        new User(UUID.randomUUID(), "participant 6"))),
                OffsetDateTime.now().plusDays(9),
                OffsetDateTime.now().plusDays(10),
                new Location("Breslau", "Jana Pawla", "2", BigDecimal.valueOf(51.1078852), BigDecimal.valueOf(17.0385376)),
                new Price(BigDecimal.TEN, "PLN"),
                10,
                "LOW");
        MatchDto match2 = new MatchDto(UUID.randomUUID(),
                new User(UUID.randomUUID(), "participant 8"),
                new HashSet<>(Arrays.asList(
                        new User(UUID.randomUUID(), "participant 1"),
                        new User(UUID.randomUUID(), "participant 2"),
                        new User(UUID.randomUUID(), "participant 3"))),
                OffsetDateTime.now().plusHours(2),
                OffsetDateTime.now().plusHours(4),
                new Location("Breslau", "Wschodnia 32", "2", BigDecimal.valueOf(51.1078852), BigDecimal.valueOf(17.0385376)),
                new Price(BigDecimal.valueOf(12), "PLN"),
                10,
                "MEDIUM");
        MatchDto match3 = new MatchDto(UUID.randomUUID(),
                new User(UUID.randomUUID(), "participant 8"),
                new HashSet<>(Arrays.asList(
                        new User(UUID.randomUUID(), "participant 1"),
                        new User(UUID.randomUUID(), "participant 2"),
                        new User(UUID.randomUUID(), "participant 3"),
                        new User(UUID.randomUUID(), "participant 4"))),
                OffsetDateTime.now().plusDays(1),
                OffsetDateTime.now().plusDays(2),
                new Location("Szydlowiec", "Nieznana", "5b", BigDecimal.valueOf(51.22823), BigDecimal.valueOf(20.86106)),
                null,
                15,
                "HIGH");
        return Arrays.asList(match1, match2, match3);
    }

    @GetMapping("/matches/{id}")
    public MatchDetailsDto getMatchDetails(@PathVariable String id) {
        return new MatchDetailsDto(UUID.randomUUID(),
                new User(UUID.randomUUID(), "participant 7"),
                new HashSet<>(Arrays.asList(
                        new User(UUID.randomUUID(), "participant 1"),
                        new User(UUID.fromString("573e1fb3-c1bc-4567-8fcd-d10f8e3699b7"), "participant 2"),
                        new User(UUID.fromString("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"), "participant 3"),
                        new User(UUID.randomUUID(), "participant 4"),
                        new User(UUID.randomUUID(), "participant 5"),
                        new User(UUID.randomUUID(), "participant 6"))),
                OffsetDateTime.now().plusDays(9),
                OffsetDateTime.now().plusDays(10),
                new Location("Szydlowiec", "Nieznana 1", "5b", BigDecimal.valueOf(51.22823), BigDecimal.valueOf(20.86106)),
                new Price(BigDecimal.TEN, "PLN"),
                10,
                "LOW",
                "Panowie takiego meczu jeszcze nie graliście. Będzie wyczepiście",
                List.of(
                        new Discussion(new User(UUID.fromString("573e1fb3-c1bc-4567-8fcd-d10f8e3699b7"), "participant 2"), OffsetDateTime.now().minusHours(1), "O kurde spelniaja sie moje marzenia, juz sie nie moge doczekac"),
                        new Discussion(new User(UUID.fromString("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"), "participant 2"), OffsetDateTime.now().minusHours(4), "Ponoc bedzie lysy i siwy, osiedlowi wymiatacze")),
                List.of(
                        new ActivityEntry(OffsetDateTime.now().minusHours(3).minusMinutes(30), "Gracz Siwy Swirus wychodzi z wydarzenia xD"),
                        new ActivityEntry(OffsetDateTime.now().minusHours(4), "Zmiana z FREE na 1 zł"),
                        new ActivityEntry(OffsetDateTime.now().minusHours(5), "Dolacza gracz Siwy Swirus")));
    }
}
