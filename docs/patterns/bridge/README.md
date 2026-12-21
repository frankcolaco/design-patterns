# Bridge Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

Bridge decouples an abstraction from its implementation so the two hierarchies can vary independently.

## 2. Real-world examples

- A remote control can operate devices from different manufacturers because the remote and device implementations are separated.
- A document editor can support several rendering engines, with the same editor controls working across each engine.
- A vehicle model can use regional rules or hardware configurations without creating a separate model class for every region.

## 3. Wikipedia definition

> The bridge pattern is a design pattern used in software engineering that is meant to "decouple an abstraction from its implementation so that the two can vary independently".

Source: [Bridge pattern - Wikipedia](https://en.wikipedia.org/wiki/Bridge_pattern)

## 4. How it is implemented in this repository

The repository contains two Bridge examples. In each example, a `Weapon` or `AbstractCorolla` abstraction holds an implementation object and delegates work to it.

### Corolla models and regional implementations

Source: `src/main/java/com/learnings/bridge/educative/`

- `AbstractCorolla` is the abstraction and stores an `AbstractCorollaImpl`.
- `Corolla_L` is a refined abstraction that adds no independent implementation hierarchy.
- `AbstractCorollaImpl` declares implementation operations.
- `Corolla_L_Impl_AsiaPacific` and `Corolla_L_Impl_NorthAmerica` provide regional implementations.

`Corolla_L` delegates `isCarRightHanded()` to the implementation. The implementation can also be changed at runtime:

```java
AbstractCorolla myCorolla =
    new Corolla_L(new Corolla_L_Impl_AsiaPacific());
System.out.println(myCorolla.isCarRightHanded());

myCorolla.setCorollaImpl(
    new Corolla_L_Impl_NorthAmerica());
System.out.println(myCorolla.isCarRightHanded());
```

This avoids duplicating the Corolla model hierarchy for each region.

### Weapons and enchantments

Source: `src/main/java/com/learnings/bridge/example/`

- `Weapon` is the abstraction and exposes `wield()`, `swing()`, and `unwield()`.
- `Sword` and `Hammer` are refined abstractions.
- `Enchantment` is the implementation interface.
- `FlyingEnchantment` and `SoulEatingEnchantment` are concrete implementations.

Each weapon holds an enchantment and delegates lifecycle behavior to it:

```java
var enchantedSword = new Sword(new SoulEatingEnchantment());
enchantedSword.wield();
enchantedSword.swing();
enchantedSword.unwield();

var enchantedHammer = new Hammer(new FlyingEnchantment());
enchantedHammer.wield();
```

Weapons can therefore be combined with enchantments independently. Adding another weapon or enchantment does not require changes to the other hierarchy.

## Run the examples

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.bridge.BridgeDemo
```

The demo prints the right-hand-drive result for the Asia-Pacific implementation, the updated result after switching implementations, and the wield/swing/unwield output for enchanted weapons.

## Key roles

| Pattern role | Corolla example | Weapon example |
|---|---|---|
| Abstraction | `AbstractCorolla` | `Weapon` |
| Refined abstraction | `Corolla_L` | `Sword`, `Hammer` |
| Implementation interface | `AbstractCorollaImpl` | `Enchantment` |
| Concrete implementations | Asia-Pacific and North America implementations | Flying and soul-eating enchantments |
| Client / entry point | `BridgeDemo` | `BridgeDemo` |
