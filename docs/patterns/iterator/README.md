# Iterator Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

Iterator lets clients traverse a collection one item at a time without exposing the collection's internal representation.

## 2. Real-world examples

- A playlist can provide a next-track operation without exposing whether its songs are stored in an array, linked list, or database.
- A file browser can let clients step through directory entries without exposing its storage details.

## 3. Wikipedia definition

Wikipedia describes Iterator as a way to access the elements of an aggregate object sequentially without exposing its underlying representation: [Iterator pattern](https://en.wikipedia.org/wiki/Iterator_pattern).

## 4. How it is implemented in this repository

The treasure-chest example iterates over items and can filter by item type; the AirForce example traverses aircraft held in multiple collections. The sections below describe both implementations and note a current limitation in the jets-only iterator.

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
