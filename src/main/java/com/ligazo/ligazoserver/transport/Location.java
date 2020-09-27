package com.ligazo.ligazoserver.transport;

import lombok.Value;

import java.math.BigDecimal;

@Value
public class Location {
    String city;
    String street;
    String streetNumber;
    BigDecimal latitude;
    BigDecimal longitude;
}
