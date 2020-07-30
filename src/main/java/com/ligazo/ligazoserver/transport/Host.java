package com.ligazo.ligazoserver.transport;


import lombok.Value;

import java.util.UUID;

@Value
public class Host {
    UUID id;
    String name;
}
