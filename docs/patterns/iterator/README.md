# Iterator Pattern

[← Back to the design patterns index](../../../README.md)

The **Iterator** pattern provides a consistent way to traverse a collection without exposing how that collection is stored. An iterator typically provides `hasNext()` to check for another element and `next()` to retrieve it.

## Examples in this repository

### Treasure chest

Source: `src/main/java/com/learnings/iterator/example/`

`TreasureChest` stores items and creates a `TreasureChestItemIterator` for a requested `ItemType`. The iterator can filter for `RING`, `WEAPON`, or `POTION`, or return all items with `ANY`. The generic `Iterator<T>` interface defines `hasNext()` and `next()`.

### Air-force aircraft

Source: `src/main/java/com/learnings/iterator/educative/`

`AirForce` contains jets, helicopters, and cargo aircraft in different collection types. It provides two iterators:

- `AirForceIterator` traverses aircraft across those collections.
- `JetsIterator` is intended to traverse only the jets.

`IteratorDemo` demonstrates both aircraft iterators and the treasure-chest filters.

## Run the example

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.iterator.IteratorDemo
```

> **Current implementation note:** `JetsIterator.hasNext()` currently returns `false`, so the jets-only loop in `IteratorDemo` does not print any aircraft. The iterator should check whether `jetsPosition` is less than the number of jets.

## Key roles

| Pattern role | Treasure chest | Air force |
|---|---|---|
| Aggregate / collection | `TreasureChest` | `AirForce` |
| Iterator interface | `example.Iterator<Item>` | `educative.Iterator` |
| Concrete iterator | `TreasureChestItemIterator` | `AirForceIterator`, `JetsIterator` |
| Client / entry point | `IteratorDemo` | `IteratorDemo` |
