# Proxy Pattern

[← Back to the design patterns index](../../../README.md)

The **Proxy** pattern provides a substitute or placeholder for another object. A proxy implements the same interface as the real subject so clients can use it through the same API, while controlling access, deferring work, or adding behavior.

Common proxy responsibilities include access control, lazy initialization, caching, logging, remote-service communication, and reference counting.

## Examples in this repository

### Wizard tower access control

Source: `src/main/java/com/learnings/proxy/example/`

`WizardTower` declares `enter(Wizard)`. `IvoryTower` is the real subject, while `WizardTowerProxy` forwards valid requests to it and limits the number of entrants to three.

The demo sends seven wizards through the proxy:

```java
WizardTower tower = new WizardTowerProxy(new IvoryTower());
tower.enter(new Wizard("Red wizard"));
tower.enter(new Wizard("Green wizard"));
```

After three successful entries, the proxy rejects further requests instead of forwarding them to `IvoryTower`.

### Remote drone control

Source: `src/main/java/com/learnings/proxy/educative/`

`IDrone` defines `land()`, `fly()`, `setX()`, `setY()`, `setZ()`, and `getLocation()`. `Drone` is the real subject and `DroneProxy` is intended to act as its local representative.

This example is illustrative: inspect the implementation before using it as a working remote or access-control proxy.

## Run the example

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.proxy.ProxyDemo
```

`ProxyDemo` runs the wizard-tower access-control example. It demonstrates that the proxy applies a policy before delegating to the real tower.

## Key roles

| Pattern role | Wizard tower | Drone |
|---|---|---|
| Subject abstraction | `WizardTower` | `IDrone` |
| Real subject | `IvoryTower` | `Drone` |
| Proxy | `WizardTowerProxy` | `DroneProxy` |
| Responsibility | Limit entries to three wizards | Represent or control remote drone operations |
| Client / entry point | `ProxyDemo` | — |
