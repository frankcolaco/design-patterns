# Visitor Pattern

[← Back to the design patterns index](../../../README.md)

The **Visitor** pattern separates operations from the object structures on which they operate. Elements expose an `accept(visitor)` method, and concrete visitors implement behavior for each concrete element type.

## Why use it?

Visitor is useful when the element types in a hierarchy are fairly stable but you expect to add new operations over them. New operations can be added as visitor implementations without putting that operation into every element class.

The trade-off is that adding a new element type requires updating the visitor interface and its implementations. Visitor is therefore a better fit when adding operations is more common than changing the element types.

## How dispatch works

The pattern relies on **double dispatch**:

1. Client code calls `element.accept(visitor)`.
2. The concrete element calls the matching visitor method, passing itself.
3. The visitor performs its operation using the concrete element's type.

For example, `F16.accept()` calls `visitor.visitF16(this)`. This selects the aircraft-specific operation without requiring the caller to inspect the element's type.

## Examples in this repository

### Aircraft metrics

Source: `src/main/java/com/learnings/visitor/educative/`

- `IAirCraft` declares `accept(IAirCraftVisitor)`.
- `F16` and `Boeing747` are concrete aircraft; each dispatches to its corresponding visitor method.
- `IAirCraftVisitor` declares a visit method for each aircraft type.
- `MetricsVisitor` is an example visitor for aircraft metrics.
- `AirForce` provides an aircraft collection, and `Client` traverses it and applies the visitor.

The client-side traversal follows this shape:

```java
Iterator<IAirCraft> planes = airForce.getIterator();
MetricsVisitor visitor = new MetricsVisitor();

while (planes.hasNext()) {
    planes.next().accept(visitor);
}
visitor.printMetricsResults();
```

The metrics methods are currently placeholders, so this sample illustrates the pattern's structure rather than producing actual metrics.

### Army unit hierarchy

Source: `src/main/java/com/learnings/visitor/gitref/`

`Commander`, `Sergent`, and `Soldier` extend `Unit`, which stores child units and traverses them. Each concrete unit dispatches to its matching overload in `UnitVisitor`, then delegates to the base class to visit its children.

`VisitorDemo` constructs a commander with two sergeants and three soldiers under each sergeant, then applies three visitors to that same tree:

```java
commander.accept(new SoldierVisitor());
commander.accept(new SergentVisitor());
commander.accept(new CommanderVisitor());
```

Each visitor can focus on its own unit type while the hierarchy handles traversal. `SoldierVisitor`, for example, prints a greeting for soldiers.

## Run the army example

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.visitor.gitref.VisitorDemo
```

The aircraft example currently has no standalone `main` method.

## Key roles

| Pattern role | Aircraft example | Army example |
|---|---|---|
| Element abstraction | `IAirCraft` | `Unit` |
| Concrete elements | `F16`, `Boeing747` | `Commander`, `Sergent`, `Soldier` |
| Visitor abstraction | `IAirCraftVisitor` | `UnitVisitor` |
| Concrete visitors | `MetricsVisitor` | `SoldierVisitor`, `SergentVisitor`, `CommanderVisitor` |
| Client / entry point | `Client` | `VisitorDemo` |
