package com.ligazo.ligazoserver.transport;

import lombok.Value;

import java.util.UUID;

@Value
public class User {
    UUID id;
    String name;
}
