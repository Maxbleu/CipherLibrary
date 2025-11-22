package org.cipherLibrary.Ciphers;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class HashingLibrary {

    private static final String ALGORITHM = "SHA-256";
    private static final String HEXFORMAT = "%02X";

    public static byte[] hash(String input) {
        byte[] hashString = null;
        try {
            MessageDigest digest = MessageDigest.getInstance(ALGORITHM);
            hashString = digest.digest(input.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        return hashString;
    }

    public static String toHexString(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = String.format(HEXFORMAT, b);
            hexString.append(hex);
        }
        return hexString.toString();
    }

}
