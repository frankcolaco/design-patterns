# Singleton Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

Singleton restricts a class to one instance and provides a shared way to access it.

## 2. Real-world examples

- An application can share one configuration registry so components read the same settings.
- A logging service may be shared to coordinate output, although dependency injection is often easier to test.

## 3. Wikipedia definition

Wikipedia describes Singleton as ensuring that a class has only one instance while providing a global access point to it: [Singleton pattern](https://en.wikipedia.org/wiki/Singleton_pattern).

## 4. How it is implemented in this repository

The examples compare eager and lazy initialization, synchronized access, double-checked locking, holder classes, and enum-based singletons. The sections below explain these implementations, their trade-offs, and how to run the demo.

## Examples in this repository

### Air Force One

Source: `src/main/java/com/learnings/singleton/educative/`

`AirforceOne` demonstrates lazy initialization: the private constructor prevents direct construction, and `getInstance()` creates the instance only when it is first requested.

```java
AirforceOne aircraft = AirforceOne.getInstance();
aircraft.fly();
```

`AirforceOneDoubleCheckedLocking` improves thread safety by checking the instance outside and inside a synchronized block. The field is marked `volatile` so concurrent threads see the fully initialized instance.

### Singleton implementations

Source: `src/main/java/com/learnings/singleton/example/`

The repository also demonstrates several Java Singleton implementations:

- `IvoryTower` uses eager initialization with a private constructor and a final static instance.
- `ThreadSafeLazyLoadingIvoryTower` synchronizes `getInstance()` and creates the instance on first use.
- `ThreadSafeDoubleCheckedLocking` combines volatile storage with local caching and two instance checks.
- `InitializingOnDemandHolderIdiom` uses a static inner holder class for lazy, thread-safe initialization.
- `BillPughImplementation` uses the same lazy holder-class approach with an additional constructor check.
- `EnumIvoryTower` uses a Java enum, which provides a concise Singleton that is also serialization-safe and protected from repeated construction.

Each implementation prevents direct construction and exposes a static `getInstance()` method, except for `EnumIvoryTower`, which is accessed through `EnumIvoryTower.INSTANCE`.

```java
IvoryTower ivoryTower = IvoryTower.getInstance();
BillPughImplementation billPugh = BillPughImplementation.getInstance();
EnumIvoryTower enumSingleton = EnumIvoryTower.INSTANCE;
```

## Run the example

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.singleton.SingletonDemo
```

`SingletonDemo` runs the Air Force One examples and prints the identity hash codes of instances created by the other implementations.

## Key roles

| Pattern role | Implementation |
|---|---|
| Singleton product | `AirforceOne`, `IvoryTower`, or another implementation in the package |
| Private constructor | Prevents callers from creating additional instances |
| Static access method | `getInstance()`; enum example uses `INSTANCE` |
| Lazy holder | `InitializingOnDemandHolderIdiom`, `BillPughImplementation` |
| Thread-safety mechanism | `synchronized`, `volatile`, holder initialization, or enum |
| Client / entry point | `SingletonDemo` |

## Implementation considerations

- Private constructors prevent normal instantiation from outside the class.
- Constructor guards in some examples reject reflective or accidental repeated initialization.
- Double-checked locking should use `volatile` to ensure safe publication.
- Static holder classes provide lazy initialization through Java class-loading rules.
- The enum implementation is the simplest choice for a conventional Java Singleton unless enum semantics are unsuitable.
- Avoid using Singleton solely as a global variable; consider dependency injection when the shared instance is a service that should be replaceable in tests.
