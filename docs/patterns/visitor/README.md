# Visitor Pattern

[← Back to the design patterns index](../../../README.md)

The **Visitor** pattern separates operations from the object structures on which they operate. Elements expose an `accept(visitor)` method, and concrete visitors implement behavior for each element type. This lets you add operations without putting every operation into the element classes.

## Why use it?

Visitor is useful when the element types in a hierarchy are fairly stable but you expect to add new operations over them. New operations can be added as visitor implementations without putting that behavior into each element.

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

Source: `src/main/java/com/learnings/visitor/gitref/concrete/` and `src/main/java/com/learnings/visitor/gitref/visitor/`

`Commander`, `Sergent`, and `Soldier` extend `Unit`, which stores child units and traverses them. Each concrete unit dispatches to its matching overload in `UnitVisitor`, then delegates traversal through its children.

`VisitorDemo` constructs a commander with two sergeants and three soldiers under each sergeant, then applies three visitors to that same tree:

```java
commander.accept(new SoldierVisitor());
commander.accept(new SergentVisitor());
commander.accept(new CommanderVisitor());
```

Each visitor can focus on its own unit type while the hierarchy handles traversal. `SoldierVisitor`, for example, prints a greeting for soldiers.

### Tax calculation for products

The same `gitref` package also demonstrates applying a different operation to unrelated concrete elements. `Necessity`, `Liquor`, and `Tobacco` each store a price and implement `accept(Visitable)`. Their `accept` methods call the corresponding overloaded method on the visitor, passing themselves. `TaxVisitor` implements those overloads and calculates the tax-inclusive price:

- Necessities: 0% tax.
- Liquor: 35% tax.
- Tobacco: 45% tax.

The dispatch and usage are illustrated in `VisitorDemo`:

```java
TaxVisitor taxVisitor = new TaxVisitor();
Necessity necessity = new Necessity(98.5);
Liquor liquor = new Liquor(1500);
Tobacco tobacco = new Tobacco(150);

System.out.println(necessity.accept(taxVisitor));
System.out.println(liquor.accept(taxVisitor));
System.out.println(tobacco.accept(taxVisitor));
```

Here the concrete product selects the matching `TaxVisitor.calculateTax(...)` overload through `accept`, so the tax rules stay in the visitor rather than being duplicated across the product classes. Adding another operation—such as a discount calculation—could be modeled with another visitor. Adding another product type, however, requires adding a corresponding overload and updating visitor implementations.

In this example, naming differs from the conventional roles: the product classes implement `concrete.Visitor`, which acts as the **element/visitable** contract (`accept(Visitable)`), while `visitor.Visitable` declares the overloaded operations and acts as the **visitor** contract. `TaxVisitor` is the concrete visitor.

## Run the examples

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.visitor.gitref.VisitorDemo
```

`VisitorDemo` runs both the army hierarchy and tax calculation examples. The aircraft metrics example is driven by `Client` and currently has no standalone `main` method.

## Key roles

| Pattern role | Aircraft metrics | Army hierarchy | Tax calculation |
|---|---|---|---|
| Element abstraction | `IAirCraft` | `Unit` | `concrete.Visitor` (named `Visitor` in code) |
| Concrete elements | `F16`, `Boeing747` | `Commander`, `Sergent`, `Soldier` | `Necessity`, `Liquor`, `Tobacco` |
| Visitor abstraction | `IAirCraftVisitor` | `UnitVisitor` | `visitor.Visitable` (named `Visitable` in code) |
| Concrete visitors | `MetricsVisitor` | `SoldierVisitor`, `SergentVisitor`, `CommanderVisitor` | `TaxVisitor` |
| Client / entry point | `Client` | `VisitorDemo` | `VisitorDemo` |
