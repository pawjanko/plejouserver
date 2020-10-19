package com.ligazo.ligazoserver.transport;

import lombok.Value;

import java.math.BigDecimal;

@Value
public class Coordinates {
    BigDecimal latitude;
    BigDecimal longitude;
}
