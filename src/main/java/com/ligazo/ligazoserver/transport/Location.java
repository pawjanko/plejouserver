package com.ligazo.ligazoserver.transport;

import lombok.Value;

import java.math.BigDecimal;

@Value
public class Location {
    String name;
    BigDecimal latitude;
    BigDecimal longitude;
}
