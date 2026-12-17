# Adapter Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

An Adapter lets a client use an existing class through a different interface, translating calls into operations that the adapted object understands.

## 2. Real-world examples

- A travel plug adapter lets a device use a different wall-socket shape without changing the device or the socket.
- A card reader exposes one media interface while adapting to several underlying card formats.
- A software payment adapter translates a common checkout interface into the API required by a specific payment provider.

## 3. Wikipedia definition

> In software engineering, the adapter pattern is a software design pattern that allows the interface of an existing class to be used as another interface. It is often used to make existing classes work with others without modifying their source code.

Source: [Adapter pattern — Wikipedia](https://en.wikipedia.org/wiki/Adapter_pattern)

## 4. How it is implemented in this repository

The repository contains two object adapters. Both wrap an existing object and expose an interface already known by the client.

### Hot-air balloon as an aircraft

Source: `src/main/java/com/learnings/adapter/educative/`

- `IAircraft` declares the client-facing `fly()` operation.
- `HotAirBalloon` provides balloon-specific operations: `inflateWithGas()` and `fly(String)`.
- `Adapter` implements `IAircraft`, stores a `HotAirBalloon`, and translates `fly()` into the balloon's two-step operation.

`AdapterDemo` constructs the adapted object and interacts with it only through `IAircraft`:

```java
HotAirBalloon hotAirBalloon = new HotAirBalloon();
Adapter hotAirBalloonAdapter = new Adapter(hotAirBalloon);

hotAirBalloonAdapter.fly();
```

The adapter gets the required gas value from the balloon, then passes it to the balloon's `fly(String)` method.

### Fishing boat as a rowing boat

Source: `src/main/java/com/learnings/adapter/example/`

- `Captain` is the client and expects a `RowingBoat`.
- `RowingBoat` declares `row()`.
- `FishingBoat` provides the incompatible `sail()` operation.
- `FishingBoatAdapter` implements `RowingBoat`, wraps a `FishingBoat`, and translates `row()` to `sail()`.

```java
var captain = new Captain(new FishingBoatAdapter());
captain.row();
```

The adapter makes the fishing boat usable by code that expects a rowing boat.

## Run the examples

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.adapter.AdapterDemo
```

The demo prints the hot-air-balloon flight output followed by the fishing-boat sailing output.

## Key roles

| Pattern role | Hot-air-balloon example | Fishing-boat example |
|---|---|---|
| Client | `AdapterDemo` | `Captain` |
| Target interface | `IAircraft` | `RowingBoat` |
| Adaptee | `HotAirBalloon` | `FishingBoat` |
| Adapter | `Adapter` | `FishingBoatAdapter` |
| Translation | `fly()` -> `inflateWithGas()` + `fly(gas)` | `row()` -> `sail()` |
