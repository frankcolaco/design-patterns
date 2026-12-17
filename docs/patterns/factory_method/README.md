# Factory Method Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

Factory Method lets a creator defer the choice of which concrete product to create to a specialized implementation.

## 2. Real-world examples

- A document application can let format-specific subclasses create the appropriate document type while sharing the open-and-edit workflow.
- A notification service can delegate creation of email, SMS, or push notifications to specialized creators.

## 3. Wikipedia definition

Wikipedia describes Factory Method as defining an interface for creating an object while allowing subclasses to choose the class to instantiate: [Factory method pattern](https://en.wikipedia.org/wiki/Factory_method_pattern).

## 4. How it is implemented in this repository

The aircraft subclasses override `makeF16()` to configure different variants, and Elf and Orc blacksmiths implement a shared weapon-manufacturing interface. A separate simple factory selects F16 variants from a string; the sections below distinguish these examples and show how to run them.

## Simple F16 factory

Source: `src/main/java/com/learnings/factory_method/educative/`

`SimpleF16Factory.makeF16(String)` is the single creation point for F16 variants:

```java
F16 f16A = SimpleF16Factory.makeF16("A");
F16 f16B = SimpleF16Factory.makeF16("B");

f16A.fly();
f16B.fly();
```

The method returns an `F16A`, `F16B`, or base `F16` according to the supplied variant. The implementation in this example is a **Simple Factory**, also described in the source comments as a Factory-style idiom rather than the full polymorphic Factory Method pattern.

## Aircraft factory method

`F16Aircraft` provides the product-construction workflow:

- `makeF16()` creates the default engine and cockpit.
- `taxi()` prepares the aircraft for flight.
- `fly()` invokes the factory method and starts the flight process.

The subclasses customize product construction:

```java
public class F16AAircraft extends F16Aircraft {
    @Override
    public F16Aircraft makeF16() {
        super.makeF16();
        engine = new F16AAircraftEngine();
        return this;
    }
}
```

`F16BAircraft` follows the same structure and installs `F16BAircraftEngine`. This is the full Factory Method idea in the example: subclasses alter a step of construction without changing the overall workflow.

## Elf and Orc blacksmiths

Source: `src/main/java/com/learnings/factory_method/example/`

`Blacksmith` declares the creation operation:

```java
public interface Blacksmith {
    Weapon manufactureWeapon(WeaponType type);
}
```

`ElfBlacksmith` and `OrcBlacksmith` implement the interface with different products:

```java
Blacksmith blacksmith = new OrcBlacksmith();
Weapon spear = blacksmith.manufactureWeapon(WeaponType.SPEAR);

blacksmith = new ElfBlacksmith();
Weapon axe = blacksmith.manufactureWeapon(WeaponType.AXE);
```

The return value is a `Weapon` interface implemented by `OrcWeapon` or `ElfWeapon` records. Each blacksmith keeps an `EnumMap` of its available weapons and uses `WeaponType` to choose the requested product.

## Run the examples

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.factory_method.FactoryDemo
```

`FactoryDemo` runs the simple F16 factory, subclass-based aircraft creation, and Elf/Orc blacksmith examples.

## Key roles

| Pattern role | F16 aircraft example | Blacksmith example |
|---|---|---|
| Product abstraction | `F16Aircraft` / `F16` | `Weapon` |
| Concrete products | `F16AAircraft`, `F16BAircraft`, `F16A`, `F16B` | `ElfWeapon`, `OrcWeapon` |
| Creator / factory abstraction | `F16Aircraft` | `Blacksmith` |
| Concrete creators | `F16AAircraft`, `F16BAircraft` | `ElfBlacksmith`, `OrcBlacksmith` |
| Factory operation | `makeF16()` | `manufactureWeapon(...)` |
| Client / entry point | `FactoryDemo` | `FactoryDemo` |

## When to use it

Use Factory Method when:

- A creator should defer the choice of concrete product to subclasses or implementations.
- The overall construction workflow is shared, but individual creation steps vary.
- Client code should depend on a product interface instead of concrete classes.
- Adding a new product should require only a new implementation rather than changes throughout the client code.

## Simple Factory vs. Factory Method

The repository contains both concepts:

- **Simple Factory:** `SimpleF16Factory` centralizes `switch`-based selection of a concrete `F16` variant.
- **Factory Method:** `F16AAircraft` and `F16BAircraft` override `makeF16()`; `ElfBlacksmith` and `OrcBlacksmith` also provide polymorphic implementations of `manufactureWeapon(...)`.
