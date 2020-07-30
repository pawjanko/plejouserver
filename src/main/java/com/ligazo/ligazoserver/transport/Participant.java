package com.ligazo.ligazoserver.transport;

import lombok.Value;

import java.util.UUID;

@Value
public class Participant { // TODO maybe some base class for Participant & Host
    UUID id;
    String name;
}
