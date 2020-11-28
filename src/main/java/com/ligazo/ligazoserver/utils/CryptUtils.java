package com.ligazo.ligazoserver.utils;

import io.seruco.encoding.base62.Base62;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.security.SecureRandom;

public class CryptUtils {
    public static String generateToken() {
        byte[] bytes = getRandomBytes();
        return base62encode(bytes);
    }

    public static String brcyptHashToken(String token) {
        return BCrypt.hashpw(token, BCrypt.gensalt());
    }

    public static boolean bcryptHashMatched(String token, String tokenHashed) {
        return BCrypt.checkpw(token, tokenHashed);
    }

    private static byte[] getRandomBytes() {
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[50];
        random.nextBytes(bytes);
        return bytes;
    }

    private static String base62encode(byte[] bytes) {
        Base62 base62encoder = Base62.createInstance();
        final byte[] encoded = base62encoder.encode(bytes);
        return new String(encoded);
    }
}
