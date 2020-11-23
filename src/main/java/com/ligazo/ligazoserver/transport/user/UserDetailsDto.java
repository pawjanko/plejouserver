package com.ligazo.ligazoserver.transport.user;

import com.ligazo.ligazoserver.transport.RateValue;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UserDetailsDto {
    UUID id;
    String name;
    String email;
    String description;
    Map<RateValue, Long> valueToQuantity;
}
