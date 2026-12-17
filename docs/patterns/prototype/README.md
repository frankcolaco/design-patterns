# Prototype Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

Prototype creates new objects by copying a configured exemplar instead of building each one from scratch.

## 2. Real-world examples

- A graphics editor can duplicate a configured shape, preserving its color, dimensions, and other settings.
- A game can copy a preconfigured enemy or character template and then customize the copy.

## 3. Wikipedia definition

Wikipedia describes Prototype as specifying the kinds of objects to create using a prototypical instance, then creating new objects by copying that prototype: [Prototype pattern](https://en.wikipedia.org/wiki/Prototype_pattern).

## 4. How it is implemented in this repository

The aircraft example clones an F16 and changes its engine; the hero example copies configured Elf or Orc role prototypes through `HeroFactoryImpl`. The sections below explain both approaches and how to run them.

## Aircraft example

Source: `src/main/java/com/learnings/prototype/educative/`

`IAircraftPrototype` defines `clone()` and `setEngine()` operations. `F16` implements the interface and returns a new `F16`, while `F16AEngine` is a specialized engine type.

```java
IAircraftPrototype prototype = new F16();

IAircraftPrototype f16A = prototype.clone();
f16A.setEngine(new F16AEngine());
f16A.fly();
```

## Hero factory example

Source: `src/main/java/com/learnings/prototype/example/`

`Prototype<T>` provides a generic `copy()` method backed by Java's `Cloneable` implementation. Mage, Beast, and Warlord classes extend `Prototype` and concrete Elf and Orc classes supply specialized implementations.

`HeroFactoryImpl` stores prototypes for each role and creates copies with `copy()`:

```java
HeroFactoryImpl factory = new HeroFactoryImpl(
        new ElfMage("cooking"),
        new ElfBeast("protecting"),
        new ElfWarlord("cleaning"));

Mage mage = factory.createMage();
Warlord warlord = factory.createWarlord();
Beast beast = factory.createBeast();
```

The factory can switch to a different prototype family, such as Orc heroes, without changing the copy operations exposed by `HeroFactory`.

## Run the example

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.prototype.PrototypeDemo
```

`PrototypeDemo` runs both the aircraft and hero-factory examples.

## Key roles

| Pattern role | Aircraft example | Hero example |
|---|---|---|
| Prototype abstraction | `IAircraftPrototype` | `Prototype<T>` |
| Concrete prototypes | `F16` | `ElfMage`, `ElfBeast`, `ElfWarlord`, `OrcMage`, `OrcBeast`, `OrcWarlord` |
| Factory / manager | — | `HeroFactoryImpl` |
| Client / entry point | `PrototypeDemo` | `PrototypeDemo` |

## When to use it

Use Prototype when:

- Creating an object from scratch is more expensive or complicated than copying it.
- A family of objects should be produced from existing configured instances.
- The caller should avoid depending on many concrete classes or constructors.
- Copies need to preserve a prototype's runtime configuration while allowing targeted changes.
