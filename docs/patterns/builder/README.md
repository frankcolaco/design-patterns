# Builder Pattern

[← Back to the design patterns index](../../../README.md)

The **Builder** pattern separates the construction of a complex object from its representation. It creates a valid object step by step and keeps long constructor argument lists under control.

This repository contains two common Builder-style examples:

- A fluent builder for creating configurable `Hero` objects.
- A Director and builder hierarchy for constructing different aircraft types.

## Hero example

Source: `src/main/java/com/learnings/builder/example/`

`Hero` is a record with required `profession` and `name` values plus optional hair, armor, and weapon values. Its nested `Builder` supplies required values through the constructor and optional values through chainable `with...()` methods.

```java
Hero mage = new Hero.Builder(Profession.MAGE, "Richie")
        .withHairColor(HairColor.BLACK)
        .withWeapon(Weapon.DAGGER)
        .build();
```

The builder validates the required arguments when it is created. `build()` then constructs the immutable `Hero` from the collected values.

The example also supports combinations such as:

- Warrior with chain-mail armor, blond long curly hair, and a sword.
- Thief with a bald head and bow.
- Mage with black hair and a dagger.

## Aircraft example

Source: `src/main/java/com/learnings/builder/educative/`

`AirCraftBuilder` defines the construction steps:

- `buildCockpit()`
- `buildEngine()`
- `buildWings()`
- `buildBathRooms()`

`F16AirCraftBuilder` and `BoeingAirCraftBuilder` implement those steps for particular aircraft. `Director` controls the construction order and decides whether to include bathrooms for a passenger aircraft.

```java
F16AirCraftBuilder builder = new F16AirCraftBuilder();
Director director = new Director(builder);
director.construct(false);
IAirCraft f16 = builder.getResult();
```

## Run the example

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.builder.BuilderDemo
```

## Key roles

| Pattern role | Hero example | Aircraft example |
|---|---|---|
| Product | `Hero` | `F16` or `Boeing747` |
| Builder | `Hero.Builder` | `AirCraftBuilder` |
| Concrete builders | — | `F16AirCraftBuilder`, `BoeingAirCraftBuilder` |
| Director | — | `Director` |
| Client / entry point | `BuilderDemo` | `BuilderDemo` |

## When to use it

Use Builder when an object:

- Has many optional configuration values.
- Requires construction in a specific sequence.
- Has several representations built from the same construction process.
- Would otherwise need a large or difficult-to-maintain constructor.
