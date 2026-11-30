# Java Design Patterns

A Java learning project with examples of object-oriented design patterns. Browse the pattern documentation below for an explanation, the example structure, and how to run it.

## Patterns

| Pattern | Example | Documentation |
|---|---|---|
| [Observer](docs/patterns/observer/README.md) | Weather and air-traffic-control examples | [Observer pattern guide](docs/patterns/observer/README.md) |
| [Visitor](docs/patterns/visitor/README.md) | Aircraft metrics, army units, and product tax calculation | [Visitor pattern guide](docs/patterns/visitor/README.md) |

## Requirements

- JDK 24
- Apache Maven

## Build

```bash
mvn compile
```

Run the Visitor examples after compiling:

```bash
java -cp target/classes com.learnings.visitor.example.VisitorDemo
```

Run the observer examples after compiling:

```bash
java -cp target/classes com.learnings.observer.ObserverDemo
java -cp target/classes com.learnings.observer.educative.ObserverDemo
```

## Project layout

```text
docs/patterns/       Pattern-specific guides
src/main/java/       Java examples
pom.xml              Maven build configuration
```

New pattern examples should get a guide under `docs/patterns/<pattern-name>/README.md` and an entry in the table above.
