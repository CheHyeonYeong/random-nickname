#!/bin/bash

# Install git hooks for the project
# Similar to husky for Node.js projects

HOOK_DIR=".git/hooks"
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

echo "Installing git hooks..."

# Create pre-commit hook
cat > "$HOOK_DIR/pre-commit" << 'EOF'
#!/bin/bash

echo "Running pre-commit checks..."

# Run checkstyle
echo ">> Checking code style..."
mvn checkstyle:check -q
if [ $? -ne 0 ]; then
    echo "❌ Checkstyle failed. Please fix the issues before committing."
    exit 1
fi

# Run tests
echo ">> Running tests..."
mvn test -q
if [ $? -ne 0 ]; then
    echo "❌ Tests failed. Please fix the issues before committing."
    exit 1
fi

echo "✅ All checks passed!"
exit 0
EOF

chmod +x "$HOOK_DIR/pre-commit"

# Create commit-msg hook
cat > "$HOOK_DIR/commit-msg" << 'EOF'
#!/bin/bash

commit_msg=$(cat "$1")

# Check commit message format
if ! echo "$commit_msg" | grep -qE "^(feat|fix|docs|style|refactor|test|chore|build|ci)(\(.+\))?: .{1,50}"; then
    echo "❌ Invalid commit message format!"
    echo ""
    echo "Expected format: <type>(<scope>): <subject>"
    echo ""
    echo "Types: feat, fix, docs, style, refactor, test, chore, build, ci"
    echo "Example: feat(generator): add Korean nickname support"
    exit 1
fi

exit 0
EOF

chmod +x "$HOOK_DIR/commit-msg"

echo "✅ Git hooks installed successfully!"
