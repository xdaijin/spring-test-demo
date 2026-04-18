# PROJECT KNOWLEDGE BASE

**Generated:** 2026-04-19
**Commit:** (no commits yet)
**Branch:** main (initial)

## OVERVIEW

Minimal demonstration project for Cucumber Behavior-Driven Development (BDD) with Java 21 and Maven. Project skeleton created, ready for Cucumber implementation. Follows standard Maven conventions with all source directories intentionally empty awaiting implementation.

## STRUCTURE
```
cucumber-deomo/
├── .idea/          # IntelliJ IDEA configuration (6 files)
├── .mvn/           # Empty Maven wrapper directory (needs wrapper files added if needed)
├── src/            # Standard Maven source hierarchy (all empty)
│   ├── main/java/kyoo/  # Empty package - production code goes here
│   ├── main/resources/  # Empty - production resources
│   ├── test/java/       # Empty - Cucumber step definitions + test runners
│   └── test/resources/  # Empty - Cucumber .feature files
├── .gitignore      # Standard Java/Maven git ignores
└── pom.xml         # Minimal Maven project configuration (no dependencies yet)
```

## WHERE TO LOOK
| Task | Location | Notes |
|------|----------|-------|
| Add Maven dependencies | `pom.xml` | Add Cucumber, JUnit, etc. here |
| Add production code | `src/main/java/kyoo/` | Empty package created |
| Add Cucumber step definitions | `src/test/java/` | Create step classes here |
| Add Cucumber feature files | `src/test/resources/` | Place .feature files here |
| IDE configuration | `.idea/` | IntelliJ compiler and project settings |

## CONVENTIONS
- **Build System**: Maven 3.x
- **Java Version**: Java 21 configured for compiler source/target (explicit in pom.xml)
- **Encoding**: UTF-8 (explicit in pom.xml)
- **Directory Layout**: Standard Maven conventions strictly followed
- **Feature Files**: Gherkin `.feature` files must follow snake_case naming
- **Package Structure**: Feature files should match Java package structure
- **Annotation Processing**: Output to `target/generated-sources/annotations` and `target/generated-test-sources/test-annotations`

## ANTI-PATTERNS (THIS PROJECT)
- **Never commit `target/` directory long-term** (already in .gitignore - currently doesn't exist in working tree)
- **`.mvn/` directory exists but is empty** - add Maven wrapper files with `mvn -N wrapper:wrapper` if needed
- **Minimal `pom.xml` has no dependencies** - needs Cucumber and JUnit dependencies added before building
- All source directories are intentionally empty - this is a skeleton project

## UNIQUE STYLES
- Project is intentionally minimal demonstration skeleton
- Expected to be populated with working Cucumber example code
- Strict adherence to standard Maven conventions
- Project name "cucumber-deomo" is likely a typo for "cucumber-demo" - kept as-is for compatibility

## COMMANDS
```bash
# Compile project
mvn compile

# Run tests
mvn test

# Clean build output
mvn clean

# Add Maven wrapper (optional)
mvn -N wrapper:wrapper
```

## NOTES
- All source directories are currently empty - skeleton ready for implementation
- No CI workflows configured - `.github/` directory doesn't exist
- No Java source files currently exist in the project
- Default coordinates: groupId: `kyoo`, artifactId: `cucumber-deomo`, version: `1.0-SNAPSHOT`
