# Decorator Pattern

[← Back to the design patterns index](../../../README.md)

The **Decorator** pattern attaches additional behavior to an object dynamically while preserving the object's interface. Decorators wrap another object with the same abstraction, add responsibilities through their own methods or method parameters, and can be combined in layers.

This differs from inheritance: behavior can be composed at runtime, and decorators can be added or removed without changing the concrete object's class.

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
