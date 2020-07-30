package com.ligazo.ligazoserver.testutil;

import com.fasterxml.jackson.databind.ObjectMapper;

public final class SerializationUtil {
    public static String asJsonString(final Object obj) {
        try {
            return new ObjectMapper().writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
