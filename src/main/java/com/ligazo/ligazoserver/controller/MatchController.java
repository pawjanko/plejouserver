package com.ligazo.ligazoserver.controller;

import com.ligazo.ligazoserver.transport.*;
import com.ligazo.ligazoserver.transport.match.MatchCreateDto;
import com.ligazo.ligazoserver.transport.match.MatchDto;
import com.ligazo.ligazoserver.transport.matchdetails.ActivityEntry;
import com.ligazo.ligazoserver.transport.matchdetails.Discussion;
import com.ligazo.ligazoserver.transport.matchdetails.MatchDetailsDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/v1")
@Slf4j
public class MatchController {

    private List<MatchDto> matches;

    public MatchController() {
        matches = Arrays.asList(
                new MatchDto(UUID.randomUUID(),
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
                        new Location("Stadion kochanego Slunska", BigDecimal.valueOf(51.1078852),
                                BigDecimal.valueOf(17.0385376)),
                        new Price(BigDecimal.TEN, "PLN", null),
                        10,
                        "LOW"),
                new MatchDto(UUID.randomUUID(),
                        new Host(UUID.randomUUID(), "participant 8"),
                        new HashSet<>(Arrays.asList(
                                new Participant(UUID.randomUUID(), "participant 1"),
                                new Participant(UUID.randomUUID(), "participant 2"),
                                new Participant(UUID.randomUUID(), "participant 3"))),
                        OffsetDateTime.now().plusHours(2),
                        OffsetDateTime.now().plusHours(4),
                        new Location("Stadinow Narodowy Warszawka", BigDecimal.valueOf(51.1078852),
                                BigDecimal.valueOf(17.0385376)),
                        new Price(BigDecimal.valueOf(12), "PLN", null),
                        10,
                        "MEDIUM"),
                new MatchDto(UUID.randomUUID(),
                        new Host(UUID.randomUUID(), "participant 5"),
                        new HashSet<>(Arrays.asList(
                                new Participant(UUID.randomUUID(), "participant 1"),
                                new Participant(UUID.randomUUID(), "participant 2"),
                                new Participant(UUID.randomUUID(), "participant 3"),
                                new Participant(UUID.randomUUID(), "participant 4"))),
                        OffsetDateTime.now().plusDays(1),
                        OffsetDateTime.now().plusDays(2),
                        new Location("Szydlowiec Komunistyczny Stadion PZPR", BigDecimal.valueOf(51.22823),
                                BigDecimal.valueOf(20.86106)),
                        null,
                        15,
                        "HIGH"),
                new MatchDto(UUID.randomUUID(),
                        new Host(UUID.randomUUID(), "participant 3"),
                        new HashSet<>(Arrays.asList(
                                new Participant(UUID.randomUUID(), "participant 1"),
                                new Participant(UUID.randomUUID(), "participant 2"),
                                new Participant(UUID.randomUUID(), "participant 3"),
                                new Participant(UUID.randomUUID(), "participant 4"))),
                        OffsetDateTime.now().plusDays(1),
                        OffsetDateTime.now().plusDays(2),
                        new Location("Antyczny Stadion Germanski w Szydlowcu", BigDecimal.valueOf(51.22823),
                                BigDecimal.valueOf(20.86106)),
                        null,
                        5,
                        "LOW"),
                new MatchDto(UUID.randomUUID(),
                        new Host(UUID.randomUUID(), "participant 2"),
                        new HashSet<>(Arrays.asList(
                                new Participant(UUID.randomUUID(), "participant 3"),
                                new Participant(UUID.randomUUID(), "participant 5"))),
                        OffsetDateTime.now().minusDays(1),
                        OffsetDateTime.now().minusDays(1),
                        new Location("Hasta la vista", BigDecimal.valueOf(51.1078852), BigDecimal.valueOf(17.0385376)),
                        new Price(BigDecimal.valueOf(500.5), "PLN", null),
                        500,
                        "HIGH")
        );
    }

    @GetMapping("/matches")
    public List<MatchDto> getAllMatches() {
        return matches;
    }

    @GetMapping("/matches/{id}")
    public MatchDetailsDto getMatchDetails(@PathVariable String id) {
        return new MatchDetailsDto(UUID.randomUUID(),
                new Host(UUID.randomUUID(), "participant 7"),
                new HashSet<>(Arrays.asList(
                        new Participant(UUID.randomUUID(), "participant 1"),
                        new Participant(UUID.fromString("573e1fb3-c1bc-4567-8fcd-d10f8e3699b7"), "participant 2"),
                        new Participant(UUID.fromString("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"), "participant 3"),
                        new Participant(UUID.randomUUID(), "participant 4"),
                        new Participant(UUID.randomUUID(), "participant 5"),
                        new Participant(UUID.randomUUID(), "participant 6"))),
                OffsetDateTime.now().plusDays(9),
                OffsetDateTime.now().plusDays(10),
                new Location("Stadion kochanego Slunska", BigDecimal.valueOf(51.22823), BigDecimal.valueOf(20.86106)),
                new Price(BigDecimal.TEN, "PLN", null),
                10,
                "LOW",
                "Panowie takiego meczu jeszcze nie graliście. Będzie wyczepiście",
                List.of(
                        new Discussion(new Participant(UUID.fromString("573e1fb3-c1bc-4567-8fcd-d10f8e3699b7"), "participant" +
                                " 2"), OffsetDateTime.now().minusHours(1), "O kurde spelniaja sie moje marzenia, juz " +
                                "sie nie moge doczekac"),
                        new Discussion(new Participant(UUID.fromString("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"), "participant" +
                                " 2"), OffsetDateTime.now().minusHours(4), "Ponoc bedzie lysy i siwy, osiedlowi " +
                                "wymiatacze")),
                List.of(
                        new ActivityEntry(OffsetDateTime.now().minusHours(3).minusMinutes(30), "Gracz Siwy Swirus " +
                                "wychodzi z wydarzenia xD"),
                        new ActivityEntry(OffsetDateTime.now().minusHours(4), "Zmiana z FREE na 1 zł"),
                        new ActivityEntry(OffsetDateTime.now().minusHours(5), "Dolacza gracz Siwy Swirus")));
    }

    @PostMapping("/matches")
    public MatchCreateDto addMatch(@RequestBody MatchCreateDto matchCreateDto) {
        log.info("POST: match creation {}", matchCreateDto);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        MatchDto match = new MatchDto(
                matchCreateDto.getId(),
                new Host(UUID.fromString(matchCreateDto.getHostId()), "new participant"),
                prepareParticipantsBasedOnTakenSpots(matchCreateDto),
                OffsetDateTime.of(LocalDate.parse(matchCreateDto.getDate(), dateTimeFormatter),
                        LocalTime.parse(matchCreateDto.getStartTime()), ZoneOffset.UTC),
                OffsetDateTime.of(LocalDate.parse(matchCreateDto.getDate(), dateTimeFormatter),
                        LocalTime.parse(matchCreateDto.getEndTime()), ZoneOffset.UTC),
                new Location(matchCreateDto.getLocationName(), matchCreateDto.getCoordinates().getLatitude(),
                        matchCreateDto.getCoordinates().getLongitude()),
                new Price(matchCreateDto.getPrice().getAmount(), matchCreateDto.getPrice().getCurrency(),
                        matchCreateDto.getPrice().getIsFree()),
                matchCreateDto.getMaxSpots(),
                matchCreateDto.getLevel().toString());
        List<MatchDto> extendedMatches = new ArrayList<>(matches);
        extendedMatches.add(match);
        this.matches = extendedMatches;
        return matchCreateDto;
    }

    @GetMapping("/matches/user/{id}")
    public List<MatchDto> getUserMatches(@PathVariable String id) {
        return matches.stream()
                .filter(matchDto -> matchDto.getHost().getName().equals("participant 5") || matchDto.getParticipants().stream().anyMatch(user -> user.getName().equals("participant 5")))
                .collect(Collectors.toList());
    }

    private Set<Participant> prepareParticipantsBasedOnTakenSpots(MatchCreateDto matchCreateDto) {
        return IntStream.range(0, matchCreateDto.getMaxSpots() - matchCreateDto.getFreeSpots())
                .mapToObj(operand -> new Participant(UUID.randomUUID(), "Participant " + (operand + 1)))
                .collect(Collectors.toSet());
    }
}
