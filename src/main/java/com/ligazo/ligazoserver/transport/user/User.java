package com.ligazo.ligazoserver.transport.user;

import com.ligazo.ligazoserver.transport.Rate;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class User {
    UUID id;
    String name;
    String email;
    String description;
    List<Rate> rates;

    public User (String id) {
        this.id = UUID.fromString(id);
    }
}
