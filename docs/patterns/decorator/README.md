# Decorator Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

Decorator adds behavior to an individual object by wrapping it with another object that preserves the same interface.

## 2. Real-world examples

- A coffee order can be wrapped with add-ons such as milk or flavoring, each adding to the order without creating a class for every combination.
- A data stream can be wrapped with compression or encryption while remaining usable through the same stream interface.

## 3. Wikipedia definition

Wikipedia describes Decorator as a pattern that attaches additional responsibilities to an object dynamically while keeping its interface unchanged: [Decorator pattern](https://en.wikipedia.org/wiki/Decorator_pattern).

## 4. How it is implemented in this repository

Both examples wrap an object that implements the same interface: `ClubbedTroll` decorates a `Troll`, while `LuxuryFittings` and `BulletProof` decorate an aircraft and add weight. The sections below explain the examples and how to run them.

## Examples in this repository

### Clubbed troll

Source: `src/main/java/com/learnings/decorator/example/`

`Troll` defines the common operations `attack()`, `getAttackPower()`, and `fleeBattle()`. `SimpleTroll` is the base component, while `ClubbedTroll` wraps another `Troll` and increases its reported attack power by 10.

`ClubbedTroll` delegates unchanged behavior to the wrapped troll and modifies only `getAttackPower()`:

```java
Troll simpleTroll = new SimpleTroll();
Troll clubbedTroll = new ClubbedTroll(simpleTroll);
System.out.println(clubbedTroll.getAttackPower());
```

### Boeing aircraft upgrades

Source: `src/main/java/com/learnings/decorator/educative/`

`IAirCraft` defines `takeOff()`, `fly()`, `land()`, and `getWeight()`. `Boeing747` is the base component, while `LuxuryFittings` and `BulletProof` are decorators that wrap an aircraft and add weight to it.

Decorators can be stacked:

```java
IAirCraft aircraft = new Boeing747();
IAirCraft luxury = new LuxuryFittings(aircraft);
IAirCraft protectedAircraft = new BulletProof(luxury);
float totalWeight = protectedAircraft.getWeight();
```

`BoeingDecorator` supplies the shared wrapper behavior. The concrete decorators add their own weight contributions and can be nested in different orders.

## Run the examples

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.decorator.DecoratorDemo
```

`DecoratorDemo` runs both the troll and Boeing aircraft examples.

## Key roles

| Pattern role | Troll example | Boeing example |
|---|---|---|
| Component | `Troll` | `IAirCraft` |
| Concrete component | `SimpleTroll` | `Boeing747` |
| Decorator abstraction | — | `BoeingDecorator` |
| Concrete decorators | `ClubbedTroll` | `LuxuryFittings`, `BulletProof` |
| Client / entry point | `DecoratorDemo` | `DecoratorDemo` |
