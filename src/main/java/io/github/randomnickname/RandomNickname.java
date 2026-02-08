package io.github.randomnickname;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Random Nickname Generator - Generates fun, memorable nicknames
 * Similar to Python's coolname library
 */
public class RandomNickname {

    private static final Random RANDOM = new SecureRandom();

    private final List<String> adjectives;
    private final List<String> nouns;
    private final List<String> verbs;
    private final List<String> adverbs;

    private static RandomNickname instance;

    private RandomNickname() {
        this.adjectives = loadWords("adjectives.txt");
        this.nouns = loadWords("nouns.txt");
        this.verbs = loadWords("verbs.txt");
        this.adverbs = loadWords("adverbs.txt");
    }

    public static synchronized RandomNickname getInstance() {
        if (instance == null) {
            instance = new RandomNickname();
        }
        return instance;
    }

    private List<String> loadWords(String filename) {
        List<String> words = new ArrayList<>();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(filename);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    words.add(line);
                }
            }
        } catch (IOException | NullPointerException e) {
            throw new RuntimeException("Failed to load word list: " + filename, e);
        }
        return words;
    }

    private String randomFrom(List<String> list) {
        return list.get(RANDOM.nextInt(list.size()));
    }

    /**
     * Generate a random nickname with 2 words (adjective + noun)
     * Example: "HappyPanda", "SwiftEagle"
     */
    public String generate() {
        return generate(2);
    }

    /**
     * Generate a random nickname with specified number of words
     * @param words number of words (2-4)
     *   2: adjective + noun (e.g., "HappyPanda")
     *   3: adjective + adjective + noun (e.g., "QuickBraveWolf")
     *   4: adverb + verb + adjective + noun (e.g., "QuietlyRunningSwiftFox")
     */
    public String generate(int words) {
        StringBuilder sb = new StringBuilder();

        switch (words) {
            case 2:
                sb.append(capitalize(randomFrom(adjectives)));
                sb.append(capitalize(randomFrom(nouns)));
                break;
            case 3:
                sb.append(capitalize(randomFrom(adjectives)));
                sb.append(capitalize(randomFrom(adjectives)));
                sb.append(capitalize(randomFrom(nouns)));
                break;
            case 4:
                sb.append(capitalize(randomFrom(adverbs)));
                sb.append(capitalize(randomFrom(verbs)));
                sb.append(capitalize(randomFrom(adjectives)));
                sb.append(capitalize(randomFrom(nouns)));
                break;
            default:
                throw new IllegalArgumentException("Words must be between 2 and 4");
        }

        return sb.toString();
    }

    /**
     * Generate a nickname with a random number suffix
     * Example: "HappyPanda42", "SwiftEagle1337"
     */
    public String generateWithNumber() {
        return generate() + RANDOM.nextInt(10000);
    }

    /**
     * Generate a nickname with underscore separator
     * Example: "happy_panda", "swift_eagle"
     */
    public String generateSnakeCase() {
        return generateSnakeCase(2);
    }

    /**
     * Generate a nickname with underscore separator
     * @param words number of words (2-4)
     */
    public String generateSnakeCase(int words) {
        StringBuilder sb = new StringBuilder();

        switch (words) {
            case 2:
                sb.append(randomFrom(adjectives).toLowerCase());
                sb.append("_");
                sb.append(randomFrom(nouns).toLowerCase());
                break;
            case 3:
                sb.append(randomFrom(adjectives).toLowerCase());
                sb.append("_");
                sb.append(randomFrom(adjectives).toLowerCase());
                sb.append("_");
                sb.append(randomFrom(nouns).toLowerCase());
                break;
            case 4:
                sb.append(randomFrom(adverbs).toLowerCase());
                sb.append("_");
                sb.append(randomFrom(verbs).toLowerCase());
                sb.append("_");
                sb.append(randomFrom(adjectives).toLowerCase());
                sb.append("_");
                sb.append(randomFrom(nouns).toLowerCase());
                break;
            default:
                throw new IllegalArgumentException("Words must be between 2 and 4");
        }

        return sb;
    }

    /**
     * Generate a nickname with hyphen separator
     * Example: "happy-panda", "swift-eagle"
     */
    public String generateKebabCase() {
        return generateKebabCase(2);
    }

    /**
     * Generate a nickname with hyphen separator
     * @param words number of words (2-4)
     */
    public String generateKebabCase(int words) {
        return generateSnakeCase(words).replace("_", "-");
    }

    /**
     * Generate a list of unique nicknames
     * @param count number of nicknames to generate
     */
    public List<String> generateBatch(int count) {
        List<String> nicknames = new ArrayList<>();
        while (nicknames.size() < count) {
            String nickname = generate();
            if (!nicknames.contains(nickname)) {
                nicknames.add(nickname);
            }
        }
        return nicknames;
    }

    private String capitalize(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }
        return word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
    }

    // Static convenience methods
    public static String randomNickname() {
        return getInstance().generate();
    }

    public static String randomNickname(int words) {
        return getInstance().generate(words);
    }

    public static void main(String[] args) {
        RandomNickname generator = RandomNickname.getInstance();

        System.out.println("=== Random Nickname Generator ===\n");

        System.out.println("2-word nicknames:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + generator.generate());
        }

        System.out.println("\n3-word nicknames:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + generator.generate(3));
        }

        System.out.println("\n4-word nicknames:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + generator.generate(4));
        }

        System.out.println("\nWith numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + generator.generateWithNumber());
        }

        System.out.println("\nSnake case:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + generator.generateSnakeCase());
        }

        System.out.println("\nKebab case:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + generator.generateKebabCase());
        }
    }
}
