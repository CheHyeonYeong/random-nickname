# Contributing to Random Nickname Generator

Thank you for your interest in contributing!

## Getting Started

1. Fork the repository
2. Clone your fork:
   ```bash
   git clone https://github.com/YOUR_USERNAME/random-nickname.git
   ```
3. Install git hooks:
   ```bash
   ./scripts/install-hooks.sh
   ```
4. Create a branch:
   ```bash
   git checkout -b feat/your-feature
   ```

## Development Setup

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Build
```bash
mvn clean install
```

### Run Tests
```bash
mvn test
```

### Check Code Style
```bash
mvn checkstyle:check
```

## Commit Message Format

We follow [Conventional Commits](https://www.conventionalcommits.org/):

```
<type>(<scope>): <subject>

<body>

<footer>
```

### Types
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation only
- `style`: Code style (formatting, etc.)
- `refactor`: Code refactoring
- `test`: Adding tests
- `chore`: Maintenance tasks
- `build`: Build system changes
- `ci`: CI configuration changes

### Examples
```
feat(generator): add Korean nickname support
fix(loader): handle empty word files gracefully
docs(readme): add usage examples
```

## Pull Request Process

1. Ensure all tests pass
2. Update documentation if needed
3. Follow the commit message format
4. Request review from maintainers

## Adding New Words

To add new words to the generator:

1. Edit the appropriate file in `src/main/resources/`:
   - `adjectives.txt` - Descriptive words
   - `nouns.txt` - Things, animals, objects
   - `verbs.txt` - Action words (present participle)
   - `adverbs.txt` - Words describing how

2. One word per line
3. Lines starting with `#` are comments
4. Keep words appropriate for all audiences

## Code of Conduct

Be respectful and inclusive. We welcome contributors from all backgrounds.

## Questions?

Open an issue or reach out to the maintainers.
