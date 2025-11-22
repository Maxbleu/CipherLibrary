package org.cipherLibrary.Ciphers;

import javax.crypto.*;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public final class AESCipherLibrary {
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/ECB/PKCS5Padding";

    public static SecretKey generarClaveSecretaAES(String ...semilla) {
        KeyGenerator keyGenerator = null;
        SecretKey secretKey = null;
        try {
            keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(128, semilla.length>0 ? new SecureRandom(String.valueOf(semilla[0]).getBytes()) : new SecureRandom());
            secretKey = keyGenerator.generateKey();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        return secretKey;
    }

    public static byte[] cifrarAES(String mensaje, SecretKey clave) {
        Cipher cifrador = null;
        byte[] mensajeCifrado = null;
        try {
            cifrador = Cipher.getInstance(ALGORITHM);
            cifrador.init(Cipher.ENCRYPT_MODE, clave);
            mensajeCifrado = cifrador.doFinal(mensaje.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException |
                 BadPaddingException e) {
            throw new RuntimeException(e);
        }

        return mensajeCifrado;
    }

    public static String decifrarAES(byte[] mensajeCifrado, SecretKey clave) {
        Cipher descifrador = null;
        byte[] mensajeDescifrado = null;
        String mensajeConvertido = null;
        try {
            descifrador = Cipher.getInstance(ALGORITHM);
            descifrador.init(Cipher.DECRYPT_MODE, clave);
            mensajeDescifrado = descifrador.doFinal(mensajeCifrado);
            mensajeConvertido = new String(mensajeDescifrado, StandardCharsets.UTF_8);
        } catch (NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | InvalidKeyException |
                 NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
        return mensajeConvertido;
    }
}
