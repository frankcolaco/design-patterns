# Java Design Patterns

A Java learning project with examples of object-oriented design patterns. Browse the pattern documentation below for an explanation, the example structure, and how to run it.

## Patterns

| Pattern | Example | Documentation |
|---|---|---|
| [Observer](docs/patterns/observer/README.md) | Weather, stock-price, and air-traffic-control examples | [Observer pattern guide](docs/patterns/observer/README.md) |
| [Visitor](docs/patterns/visitor/README.md) | Aircraft metrics, army units, and product tax calculation | [Visitor pattern guide](docs/patterns/visitor/README.md) |
| [Iterator](docs/patterns/iterator/README.md) | Treasure-chest filtering and mixed air-force collections | [Iterator pattern guide](docs/patterns/iterator/README.md) |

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

Run the Observer examples after compiling:

```bash
java -cp target/classes com.learnings.observer.ObserverDemo
java -cp target/classes com.learnings.observer.educative.ObserverDemo
```

Run the Iterator examples after compiling:

```bash
java -cp target/classes com.learnings.iterator.IteratorDemo
```

The Iterator examples cover two traversal scenarios:

- A treasure chest can return an iterator filtered by item type (`ANY`, `WEAPON`, `RING`, or `POTION`).
- An air-force collection can return separate iterators for all aircraft or for jets only.

## Project layout

```text
docs/patterns/       Pattern-specific guides
src/main/java/       Java examples
pom.xml              Maven build configuration
```

New pattern examples should get a guide under `docs/patterns/<pattern-name>/README.md` and an entry in the table above.
