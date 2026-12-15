package de.likeherotozero.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswortHasherTest {

    @Test
    void korrektesPasswortWirdAkzeptiert() {
        String hash = PasswortHasher.hash("Porter2026");
        assertTrue(PasswortHasher.pruefe("Porter2026", hash));
    }

    @Test
    void falschesPasswortWirdAbgelehnt() {
        String hash = PasswortHasher.hash("Porter2026");
        assertFalse(PasswortHasher.pruefe("Porter2025", hash));
    }

    @Test
    void gleichesPasswortErgibtUnterschiedlicheHashes() {
        String hash1 = PasswortHasher.hash("Porter2026");
        String hash2 = PasswortHasher.hash("Porter2026");
        assertNotEquals(hash1, hash2);
    }

    @Test
    void hashHatErwartetesFormatUndEnthaeltKeinenKlartext() {
        String hash = PasswortHasher.hash("Porter2026");
        String[] teile = hash.split(":");
        assertEquals(3, teile.length);
        assertEquals("600000", teile[0]);
        assertFalse(hash.contains("Porter2026"));
    }
}