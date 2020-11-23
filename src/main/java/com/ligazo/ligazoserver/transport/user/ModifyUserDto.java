package com.ligazo.ligazoserver.transport.user;

import lombok.Data;

@Data
public class ModifyUserDto {
    String email;
    String description;
}
