package com.ligazo.ligazoserver.transport;


import java.util.UUID;

import lombok.Value;

@Value
public class Host {
    UUID id;
    String name;
}
