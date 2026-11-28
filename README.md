# Java Design Patterns

A Java learning project with examples of object-oriented design patterns. Browse the pattern documentation below for an explanation, the example structure, and how to run it.

## Patterns

| Pattern | Example | Documentation |
|---|---|---|
| [Visitor](docs/patterns/visitor/README.md) | Aircraft and army-unit examples | [Visitor pattern guide](docs/patterns/visitor/README.md) |

## Requirements

- JDK 24
- Apache Maven

## Build

```bash
mvn compile
```

To run the army hierarchy example after compiling:

```bash
java -cp target/classes com.learnings.visitor.gitref.VisitorDemo
```

## Project layout

```text
docs/patterns/       Pattern-specific guides
src/main/java/       Java examples
pom.xml              Maven build configuration
```

New pattern examples should get a guide under `docs/patterns/<pattern-name>/README.md` and an entry in the table above.
