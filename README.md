# Random Nickname Generator

A Java library for generating random, memorable nicknames. Inspired by Python's `coolname` library.

## Features

- Generate random nicknames with 2-4 words
- Multiple output formats: PascalCase, snake_case, kebab-case
- Add random number suffixes
- Batch generation with uniqueness guarantee
- Thread-safe singleton pattern
- Customizable word lists

## Installation

### Maven

```xml
<dependency>
    <groupId>io.github.randomnickname</groupId>
    <artifactId>random-nickname</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Gradle

```groovy
implementation 'io.github.randomnickname:random-nickname:1.0.0'
```

## Usage

### Basic Usage

```java
import io.github.randomnickname.RandomNickname;

// Get the singleton instance
RandomNickname generator = RandomNickname.getInstance();

// Generate a 2-word nickname (default)
String nickname = generator.generate();
// Example: "HappyPanda", "SwiftEagle"

// Or use the static method
String nickname = RandomNickname.randomNickname();
```

### Word Count Options

```java
// 2 words: adjective + noun
generator.generate(2);  // "BraveTiger"

// 3 words: adjective + adjective + noun
generator.generate(3);  // "QuickBraveWolf"

// 4 words: adverb + verb + adjective + noun
generator.generate(4);  // "SilentlyRunningSwiftFox"
```

### Different Formats

```java
// PascalCase (default)
generator.generate();           // "HappyPanda"

// With number suffix
generator.generateWithNumber(); // "HappyPanda42"

// snake_case
generator.generateSnakeCase();  // "happy_panda"

// kebab-case
generator.generateKebabCase();  // "happy-panda"
```

### Batch Generation

```java
// Generate 10 unique nicknames
List<String> nicknames = generator.generateBatch(10);
```

## Building

```bash
mvn clean install
```

## Running Tests

```bash
mvn test
```

## Running Demo

```bash
mvn exec:java -Dexec.mainClass="io.github.randomnickname.RandomNickname"
```

## Customization

You can customize the word lists by modifying the resource files:

- `src/main/resources/adjectives.txt`
- `src/main/resources/nouns.txt`
- `src/main/resources/verbs.txt`
- `src/main/resources/adverbs.txt`

## License

MIT License

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.
