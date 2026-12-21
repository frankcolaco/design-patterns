# Java Design Patterns

A Java learning project with examples of object-oriented design patterns. Browse the pattern documentation below for an explanation, the example structure, and how to run it.

## Patterns

| Pattern | Example | Documentation |
|---|---|---|
| [Adapter](docs/patterns/adapter/README.md) | Hot-air-balloon to aircraft and fishing-boat to rowing-boat adapters | [Adapter pattern guide](docs/patterns/adapter/README.md) |
| [Bridge](docs/patterns/bridge/README.md) | Car models with regional implementations and weapons with enchantments | [Bridge pattern guide](docs/patterns/bridge/README.md) |
| [Builder](docs/patterns/builder/README.md) | Fluent Hero construction and aircraft construction | [Builder pattern guide](docs/patterns/builder/README.md) |
| [Singleton](docs/patterns/singleton/README.md) | Shared Air Force One instances and multiple initialization strategies | [Singleton pattern guide](docs/patterns/singleton/README.md) |
| [Decorator](docs/patterns/decorator/README.md) | Aircraft weight modifiers and clubbed troll | [Decorator pattern guide](docs/patterns/decorator/README.md) |
| [Proxy](docs/patterns/proxy/README.md) | Wizard-tower access control and remote-drone proxy | [Proxy pattern guide](docs/patterns/proxy/README.md) |
| [Observer](docs/patterns/observer/README.md) | Weather, stock-price, and air-traffic-control examples | [Observer pattern guide](docs/patterns/observer/README.md) |
| [Visitor](docs/patterns/visitor/README.md) | Aircraft metrics, army units, and product tax calculation | [Visitor pattern guide](docs/patterns/visitor/README.md) |
| [Iterator](docs/patterns/iterator/README.md) | Treasure-chest filtering and mixed air-force collections | [Iterator pattern guide](docs/patterns/iterator/README.md) |
| [Prototype](docs/patterns/prototype/README.md) | Aircraft cloning and Elf/Orc hero prototypes | [Prototype pattern guide](docs/patterns/prototype/README.md) |
| [Factory Method](docs/patterns/factory_method/README.md) | F16 variants and Elf/Orc weapon manufacturing | [Factory Method pattern guide](docs/patterns/factory_method/README.md) |
| [Abstract Factory](docs/patterns/abstract_factory/README.md) | Coordinated F16/Boeing aircraft parts and Elf/Orc kingdoms | [Abstract Factory pattern guide](docs/patterns/abstract_factory/README.md) |

## Requirements

- JDK 24
- Apache Maven

## Build

```bash
mvn compile
```

Run the Adapter examples after compiling:

```bash
java -cp target/classes com.learnings.adapter.AdapterDemo
```

Run the Bridge examples after compiling:

```bash
java -cp target/classes com.learnings.bridge.BridgeDemo
```

The Bridge examples demonstrate:

- A `Corolla_L` abstraction that can switch between North American and Asia-Pacific implementations.
- Weapons that delegate activation, application, and deactivation behavior to interchangeable enchantments.

Run the Builder examples after compiling:

```bash
java -cp target/classes com.learnings.builder.BuilderDemo
```

Run the Singleton example after compiling:

```bash
java -cp target/classes com.learnings.singleton.SingletonDemo
```

Run the Decorator examples after compiling:

```bash
java -cp target/classes com.learnings.decorator.DecoratorDemo
```

Run the Proxy examples after compiling:

```bash
java -cp target/classes com.learnings.proxy.ProxyDemo
```

Run the Visitor examples after compiling:

```bash
java -cp target/classes com.learnings.visitor.example.VisitorDemo
```

Run the Observer examples after compiling:

```bash
java -cp target/classes com.learnings.observer.ObserverDemo
java -cp target/classes com.learnings.observer.educative.ObserverDemo
```

Run the Iterator examples after compiling:

```bash
java -cp target/classes com.learnings.iterator.IteratorDemo
```

The Iterator examples cover two traversal scenarios:

- A treasure chest can return an iterator filtered by item type (`ANY`, `WEAPON`, `RING`, or `POTION`).
- An air-force collection can return separate iterators for all aircraft or for jets only.

Run the Prototype examples after compiling:

```bash
java -cp target/classes com.learnings.prototype.PrototypeDemo
```

The Prototype examples cover two cloning scenarios:

- An F16 prototype is cloned and configured with an F16A engine.
- Elf and Orc hero prototypes are copied to create mages, warlords, and beasts.

Run the Factory Method examples after compiling:

```bash
java -cp target/classes com.learnings.factory_method.FactoryDemo
```

The Factory Method examples cover three creation approaches:

- A simple factory creates F16A or F16B variants from a variant string.
- Subclasses of `F16Aircraft` override `makeF16()` to install variant-specific engines.
- Orc and Elf blacksmith implementations manufacture their own weapon variants.

Run the Abstract Factory examples after compiling:

```bash
java -cp target/classes com.learnings.abstract_factory.AbstractFactoryDemo
```

The Abstract Factory examples demonstrate:

- F16 and Boeing factories that create coordinated engine, cockpit, and wing families.
- Elf and Orc factories that create coordinated king, castle, and army families.

## Project layout

```text
docs/patterns/       Pattern-specific guides
docs/skills          Documentation-writing instructions
src/main/java/       Java examples
pom.xml              Maven build configuration
```

New pattern examples should get a guide under `docs/patterns/<pattern-name>/README.md` and an entry in the table above. Pattern guides should explain the pattern briefly, give real-world examples, include its standard Wikipedia description, and connect the concepts to the code in this repository.
