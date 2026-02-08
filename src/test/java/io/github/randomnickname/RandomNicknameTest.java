package io.github.randomnickname;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class RandomNicknameTest {

    private RandomNickname generator;

    @BeforeEach
    void setUp() {
        generator = RandomNickname.getInstance();
    }

    @Test
    void testGenerate2Words() {
        String nickname = generator.generate();
        assertNotNull(nickname);
        assertFalse(nickname.isEmpty());
        assertTrue(Character.isUpperCase(nickname.charAt(0)));
    }

    @Test
    void testGenerate3Words() {
        String nickname = generator.generate(3);
        assertNotNull(nickname);
        assertFalse(nickname.isEmpty());
    }

    @Test
    void testGenerate4Words() {
        String nickname = generator.generate(4);
        assertNotNull(nickname);
        assertFalse(nickname.isEmpty());
    }

    @Test
    void testGenerateWithNumber() {
        String nickname = generator.generateWithNumber();
        assertNotNull(nickname);
        assertTrue(nickname.matches(".*\\d+$"));
    }

    @Test
    void testGenerateSnakeCase() {
        String nickname = generator.generateSnakeCase();
        assertNotNull(nickname);
        assertTrue(nickname.contains("_"));
        assertEquals(nickname, nickname.toLowerCase());
    }

    @Test
    void testGenerateKebabCase() {
        String nickname = generator.generateKebabCase();
        assertNotNull(nickname);
        assertTrue(nickname.contains("-"));
        assertEquals(nickname, nickname.toLowerCase());
    }

    @Test
    void testGenerateBatch() {
        List<String> nicknames = generator.generateBatch(10);
        assertEquals(10, nicknames.size());

        Set<String> uniqueNicknames = new HashSet<>(nicknames);
        assertEquals(10, uniqueNicknames.size());
    }

    @Test
    void testStaticMethod() {
        String nickname = RandomNickname.randomNickname();
        assertNotNull(nickname);
        assertFalse(nickname.isEmpty());
    }

    @Test
    void testInvalidWordCount() {
        assertThrows(IllegalArgumentException.class, () -> generator.generate(1));
        assertThrows(IllegalArgumentException.class, () -> generator.generate(5));
    }

    @Test
    void testRandomness() {
        Set<String> nicknames = new HashSet<>();
        for (int i = 0; i < 100; i++) {
            nicknames.add(generator.generate());
        }
        assertTrue(nicknames.size() > 50, "Should generate diverse nicknames");
    }

    @Test
    void testSingleton() {
        RandomNickname instance1 = RandomNickname.getInstance();
        RandomNickname instance2 = RandomNickname.getInstance();
        assertSame(instance1, instance2);
    }
}
