# Observer Pattern

[← Back to the design patterns index](../../../README.md)

## 1. In one sentence

Observer lets a subject notify its registered observers whenever its state changes.

## 2. Real-world examples

- News subscribers receive a notification whenever a publisher releases a new article.
- A stock-price dashboard updates its displays when the price feed reports new values.

## 3. Wikipedia definition

Wikipedia describes Observer as a one-to-many dependency in which a state change in one object causes its dependents to be notified and updated: [Observer pattern](https://en.wikipedia.org/wiki/Observer_pattern).

## 4. How it is implemented in this repository

Weather and stock subjects notify registered observers, while an aircraft/air-traffic-control example illustrates another subject-observer arrangement. The sections below explain push and pull notification styles, identify the implementation caveats, and show how to run the examples.

## Refactored package structure

The Observer implementation is organized by responsibility:

```text
src/main/java/com/learnings/observer/
├── ObserverDemo.java
├── example/
│   ├── WeatherType.java
│   ├── observers/
│   └── subjects/
└── educative/
```

The `example` package contains weather and stock-price implementations. The `educative` package contains an air-traffic-control example.

## Push and pull notification models

The Observer pattern can communicate changed state in two common ways:

- **Push:** The subject includes the changed data in each notification.
- **Pull:** The subject sends a minimal notification or the subject itself, and the observer queries the subject for the state it needs.

These are notification payload choices rather than separate observer patterns.

### Weather example: push

`Weather.notifyObservers()` calls `update(currentWeather)` and passes the new `WeatherType` directly to each observer:

- `Weather` owns and advances the current weather state.
- `WeatherObserver` declares `update(WeatherType)`.
- `Orcs` and `Hobbits` implement `WeatherObserver` and react to the pushed value.

### Stock example: push

`StockGrabber` stores IBM, Apple, and Google prices and implements the `Subject` interface:

- `StockGrabber.register(Observer)` adds an observer.
- `StockGrabber.unregister(Observer)` removes an observer.
- Every price setter updates the subject state and calls `notifyObservers()`.
- `StockObserver` receives the current prices through `update(ibmPrice, applePrice, googlePrice)` and prints them.

This is a push-based implementation because each stock value is passed to every observer in the notification.

### Air-traffic-control example: illustrative pull/push discussion

`ISubject` defines `addObserver`, `removeObserver`, and `notifyObserver` operations. `ControlTower` stores `IObserver` instances and calls `update(...)` for each registered observer.

The current implementation passes `null`, and `ControlTower.removeObserver()` is empty. The comment in `notifyObserver()` discusses passing `this` or typed state instead; this example is therefore illustrative rather than a complete, production-ready implementation.

## Examples in this repository

### Weather observers

Source: `src/main/java/com/learnings/observer/example/`

- `WeatherType` enumerates sunny, rainy, windy, and cold weather.
- `subjects/Weather` owns the current weather, manages subscriptions, advances the weather, and notifies observers.
- `observers/WeatherObserver` defines the weather observer contract.
- `observers/Orcs` and `observers/Hobbits` react to pushed weather values.
- `ObserverDemo` creates a weather subject, subscribes both observers, and advances the weather four times.

### Stock-price observers

Source: `src/main/java/com/learnings/observer/example/`

- `subjects/Subject` defines register, unregister, and notification operations.
- `subjects/StockGrabber` owns the stock prices and pushes each updated price set to observers.
- `observers/Observer` defines `update(double, double, double)`.
- `observers/StockObserver` stores and prints the received stock prices and automatically registers itself with the supplied subject.
- `ObserverDemo` creates two stock observers and demonstrates notifications after price changes and unsubscribe behavior.

### Air-traffic-control example

Source: `src/main/java/com/learnings/observer/educative/`

- `ISubject` defines registration, removal, and notification operations.
- `ControlTower` stores `IObserver` instances and notifies them.
- `F16` registers with the tower when constructed and attempts to unsubscribe when landing.
- `ObserverDemo` runs the example.

## Run the examples

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.observer.ObserverDemo
```

`ObserverDemo` runs the weather and stock-price examples.

To run the air-traffic-control example instead:

```bash
java -cp target/classes com.learnings.observer.educative.ObserverDemo
```

## Key roles

| Pattern role | Weather example | Stock example | Air-traffic-control example |
|---|---|---|---|
| Subject | `Weather` | `StockGrabber` | `ControlTower` |
| Observer abstraction | `WeatherObserver` | `Observer` | `IObserver` |
| Concrete observers | `Orcs`, `Hobbits` | `StockObserver` | `F16` |
| Notification style | Pushes `WeatherType` | Pushes IBM, Apple, and Google prices | Currently passes `null` |
| Demo entry point | `com.learnings.observer.ObserverDemo` | `com.learnings.observer.ObserverDemo` | `com.learnings.observer.educative.ObserverDemo` |

## When to use it

Use Observer when:

- One object's state change must update multiple dependent objects.
- Subscribers need to be added or removed dynamically.
- The subject should not depend directly on concrete observer classes.
- Changes can be propagated through push notifications or pull-based queries.
