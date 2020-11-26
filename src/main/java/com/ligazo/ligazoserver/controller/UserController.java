package com.ligazo.ligazoserver.controller;

import com.ligazo.ligazoserver.transport.Rate;
import com.ligazo.ligazoserver.transport.RateValue;
import com.ligazo.ligazoserver.transport.user.ModifyUserDto;
import com.ligazo.ligazoserver.transport.user.User;
import com.ligazo.ligazoserver.transport.user.UserDetailsDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/v1")
@Slf4j
public class UserController {

    private User user = new User(
            UUID.fromString("573e1fb3-c1bc-4567-8fcd-d10f8e3699b7"),
            "Lukaszek Orzug",
            "orzug@plejou.com",
            "Obija ryło w kickboxingu, szuka sparing partnerów",
            List.of(
                    new Rate(
                            new User("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"),
                            new User("573e1fb3-c1bc-4567-8fcd-d10f8e3699b6"),
                            RateValue.DID_NOT_PAY,
                            LocalDate.now()),
                    new Rate(
                            new User("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"),
                            new User("573e1fb3-c1bc-4567-8fcd-d10f8e3699b6"),
                            RateValue.DID_NOT_COME,
                            LocalDate.now()),
                    new Rate(
                            new User("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"),
                            new User("573e1fb3-c1bc-4567-8fcd-d10f8e3699b6"),
                            RateValue.WAS_LATE,
                            LocalDate.now()),
                    new Rate(
                            new User("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"),
                            new User("573e1fb3-c1bc-4567-8fcd-d10f8e3699b6"),
                            RateValue.GREAT_PERFORMANCE,
                            LocalDate.now()),
                    new Rate(
                            new User("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"),
                            new User("573e1fb3-c1bc-4567-8fcd-d10f8e3699b6"),
                            RateValue.TEAM_PLAYER,
                            LocalDate.now()),
                    new Rate(
                            new User("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"),
                            new User("573e1fb3-c1bc-4567-8fcd-d10f8e3699b6"),
                            RateValue.WELL_PREPARED,
                            LocalDate.now()),
                    new Rate(
                            new User("0a0a47a8-0b8e-4f5b-ba74-e4b83bfed38a"),
                            new User("573e1fb3-c1bc-4567-8fcd-d10f8e3699b6"),
                            RateValue.DID_NOT_PAY,
                            LocalDate.now())
            )
    );

    @GetMapping("/users/{id}")
    public UserDetailsDto getUserDetails(@PathVariable String id) {
        return new UserDetailsDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getDescription(),
                prepareRateValueToQuantity(user.getRates())
        );
    }

    @PatchMapping("/users/{id}")

    public UserDetailsDto modifyUser(@PathVariable String id, @RequestBody ModifyUserDto modifyUserDto) {
        user.setEmail(modifyEmailIfChanged(user.getEmail(), modifyUserDto.getEmail()));
        user.setDescription(modifyDescriptionIfChange(user.getDescription(), modifyUserDto.getDescription()));
        return new UserDetailsDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getDescription(),
                prepareRateValueToQuantity(user.getRates())
        );
    }

    private List<UserDetailsDto.RateQuantity> prepareRateValueToQuantity(List<Rate> rates) {
        return rates.stream()
                .collect(Collectors.groupingBy(Rate::getValue, Collectors.counting()))
                .entrySet().stream()
                .map(rateValueLongEntry -> new UserDetailsDto.RateQuantity(rateValueLongEntry.getKey(), rateValueLongEntry.getValue()))
                .collect(Collectors.toList());

    }

    private String modifyEmailIfChanged(String currentEmail, String changedEmail) {
        return Optional.ofNullable(changedEmail)
                .filter(newEmail -> !currentEmail.equals(newEmail))
                .orElse(currentEmail);
    }

    private String modifyDescriptionIfChange(String currentDescription, String changedDescription) {
        return Optional.ofNullable(changedDescription)
                .filter(newDescription -> !currentDescription.equals(changedDescription))
                .orElse(currentDescription);
    }

}
