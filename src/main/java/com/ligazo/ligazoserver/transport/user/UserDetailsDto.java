package com.ligazo.ligazoserver.transport.user;

import com.ligazo.ligazoserver.transport.RateValue;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UserDetailsDto {
    UUID id;
    String name;
    String email;
    String description;
    List<RateQuantity> rates;

    @Data
    @AllArgsConstructor
    public static class RateQuantity {
        RateValue rateValue;
        Long quantity;
    }
}
