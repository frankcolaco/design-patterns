# Abstract Factory Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

Abstract Factory creates families of related objects through a shared factory interface, without exposing their concrete classes.

## 2. Real-world examples

- A UI toolkit can provide a matching family of buttons, menus, and dialogs for a particular operating system.
- A vehicle factory can produce compatible engine, chassis, and interior components for one vehicle model.

## 3. Wikipedia definition

Wikipedia describes Abstract Factory as an interface for creating related or dependent object families without specifying their concrete classes: [Abstract factory pattern](https://en.wikipedia.org/wiki/Abstract_factory_pattern).

## 4. How it is implemented in this repository

Two examples create consistent product families: aircraft factories build engines, cockpits, and wings; kingdom factories build Elf or Orc kings, castles, and armies. The following sections explain the classes, factory roles, and how to run each example.

## Aircraft family example

Source: `src/main/java/com/learnings/abstract_factory/educative/`

`IAircraftFactory` defines a factory for an aircraft family:

```java
public interface IAircraftFactory {
    IEngine createEngine();
    IWings createWings();
    ICockpit createCockpit();
    String getAirCraftName();
}
```

`F16Factory` and `Boeing747Factory` implement the interface with their own compatible product families:

```java
F16Factory f16Factory = new F16Factory();
Boeing747Factory boeing747Factory = new Boeing747Factory();

AirCraft f16 = new AirCraft(f16Factory);
AirCraft boeing747 = new AirCraft(boeing747Factory);

f16.fly();
boeing747.fly();
```

`AirCraft.makeAircraft()` asks the supplied factory for an engine, cockpit, and wings. Switching from `F16Factory` to `Boeing747Factory` changes the complete set of parts without changing the `AirCraft` workflow.

### Aircraft products

| Abstract product | F16 family | Boeing family |
|---|---|---|
| Engine | `F16Engine` | `BoeingEngine` |
| Cockpit | `F16Cockpit` | `BoeingCockpit` |
| Wings | `F16Wings` | `BoeingWings` |

The abstract interfaces are `IEngine`, `ICockpit`, and `IWings`.

## Elf and Orc kingdom example

Source: `src/main/java/com/learnings/abstract_factory/example/`

`KingdomFactory` creates the three related products that make up a kingdom:

```java
public interface KingdomFactory {
    Castle createCastle();
    King createKing();
    Army createArmy();
}
```

The Elf and Orc implementations provide their own consistent families:

```java
KingdomFactory kingdomFactory =
        Kingdom.FactoryMaker.makeFactory(Kingdom.FactoryMaker.KingdomType.ELF);

kingdom.setArmy(kingdomFactory.createArmy());
kingdom.setCastle(kingdomFactory.createCastle());
kingdom.setKing(kingdomFactory.createKing());
```

`FactoryMaker.makeFactory(...)` selects the concrete factory from a `KingdomType` enum. The returned factory can then create a complete Elf or Orc kingdom through the shared `KingdomFactory` interface.

### Kingdom products

| Abstract product | Elf family | Orc family |
|---|---|---|
| King | `ElfKing` | `OrcKing` |
| Castle | `ElfCastle` | `OrcCastle` |
| Army | `ElfArmy` | `OrcArmy` |

The abstract product interfaces are `King`, `Castle`, and `Army`.

## Run the examples

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.abstract_factory.AbstractFactoryDemo
```

`AbstractFactoryDemo` creates one aircraft from each aircraft family and one Elf kingdom. `FactoryMaker` also supports the Orc kingdom family.

## Key roles

| Pattern role | Aircraft example | Kingdom example |
|---|---|---|
| Abstract factory | `IAircraftFactory` | `KingdomFactory` |
| Concrete factories | `F16Factory`, `Boeing747Factory` | `ElfKingdomFactory`, `OrcKingdomFactory` |
| Abstract products | `IEngine`, `ICockpit`, `IWings` | `King`, `Castle`, `Army` |
| Concrete products | F16 and Boeing part classes | Elf and Orc kingdom classes |
| Client | `AirCraft` | `Kingdom` |
| Entry point | `AbstractFactoryDemo` | `AbstractFactoryDemo` |

## When to use it

Use Abstract Factory when:

- A system must create multiple related objects as a consistent family.
- Concrete product combinations should not be mixed accidentally.
- Client code should depend on product and factory interfaces rather than concrete classes.
- A family can be replaced as a unit, such as switching aircraft or kingdom variants.

## Factory Method vs. Abstract Factory

- **Factory Method** delegates creation of one product through an overridden method.
- **Abstract Factory** creates several related products through one concrete factory implementation.

This repository demonstrates the distinction: `F16Aircraft.makeF16()` customizes one aircraft product in the Factory Method package, while `IAircraftFactory` and `KingdomFactory` create coordinated groups of products in the Abstract Factory package.
