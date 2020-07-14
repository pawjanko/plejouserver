package com.ligazo.ligazoserver.transport;

import java.util.UUID;

import lombok.Value;

@Value
public class Participant { // TODO maybe some base class for Participant & Host
    UUID id;
    String name;
}
