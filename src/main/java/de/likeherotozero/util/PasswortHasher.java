package de.likeherotozero.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class PasswortHasher {

    private static final String ALGORITHMUS = "PBKDF2WithHmacSHA256";
    private static final int ITERATIONEN = 600_000;
    private static final int SALT_BYTES = 16;
    private static final int SCHLUESSEL_BITS = 256;
    private static final SecureRandom ZUFALL = new SecureRandom();

    private PasswortHasher() {
    }

    /** Erzeugt einen Hash im Format "iterationen:salt:hash" (Salt und Hash Base64-kodiert). */
    public static String hash(String passwort) {
        byte[] salt = new byte[SALT_BYTES];
        ZUFALL.nextBytes(salt);
        byte[] hash = pbkdf2(passwort.toCharArray(), salt, ITERATIONEN);
        return ITERATIONEN + ":" + Base64.getEncoder().encodeToString(salt)
                + ":" + Base64.getEncoder().encodeToString(hash);
    }

    /** Prüft ein eingegebenes Passwort gegen den gespeicherten Hash. */
    public static boolean pruefe(String passwort, String gespeicherterHash) {
        String[] teile = gespeicherterHash.split(":");
        int iterationen = Integer.parseInt(teile[0]);
        byte[] salt = Base64.getDecoder().decode(teile[1]);
        byte[] erwartet = Base64.getDecoder().decode(teile[2]);
        byte[] berechnet = pbkdf2(passwort.toCharArray(), salt, iterationen);
        return MessageDigest.isEqual(erwartet, berechnet);
    }

    private static byte[] pbkdf2(char[] passwort, byte[] salt, int iterationen) {
        try {
            PBEKeySpec spec = new PBEKeySpec(passwort, salt, iterationen, SCHLUESSEL_BITS);
            return SecretKeyFactory.getInstance(ALGORITHMUS).generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalStateException("Passwort-Hashing nicht verfügbar", e);
        }
    }
}