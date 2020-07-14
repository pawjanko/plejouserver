package com.ligazo.ligazoserver.transport;

import java.math.BigDecimal;

import lombok.Value;

@Value
public class Price {
    BigDecimal amount;
    String currency;
}
