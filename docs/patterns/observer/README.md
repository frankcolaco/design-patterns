# Observer Pattern

[← Back to the design patterns index](../../../README.md)

The **Observer** pattern defines a one-to-many relationship between a subject (also called a publisher or observable) and its observers (subscribers). Observers register with the subject; when the subject's state changes, it notifies the registered observers. This lets the subject publish changes without depending on the concrete behavior of each observer.

## Roles and flow

1. An observer subscribes to a subject.
2. The subject changes its state.
3. The subject notifies its observers.
4. Each observer responds to the update.
5. An observer can unsubscribe when it no longer wants updates.

In this repository, `Weather` is the subject, `WeatherObserver` is the observer interface, and `Orcs` and `Hobbits` are concrete observers. The `Weather` subject advances through the `WeatherType` values in `timePasses()` and sends the new value to every observer. The other example uses an air-traffic-control scenario: `ControlTower` is the subject and `F16` is an observer.

## Push and pull notification models

The Observer pattern can communicate changed state in two common ways:

- **Push:** The subject includes the changed data in the notification. Observers receive what the subject chooses to send, whether or not they need every part of it. This is straightforward and avoids a follow-up query, but can couple the callback to the data being sent.
- **Pull:** The subject notifies observers that something changed, without sending the state (or with only a minimal signal). An observer then queries the subject for the information it needs. This can let observers choose what to read, but requires the subject to expose query methods and can cause extra calls.

These are alternatives for the notification payload, not different observer patterns. A notification that carries the subject itself can also be called push-style: it pushes a reference, while the observer pulls the specific state it needs by querying that reference.

### Which model do these examples use?

The `gitref` weather example is **push-based**: `Weather.notifyObservers()` calls `update(currentWeather)`, passing the new `WeatherType` directly. `Orcs` and `Hobbits` use that value in their callbacks.

The `educative` example is intended to illustrate the choice, but it does not currently implement a working pull flow. `ControlTower.notifyObserver()` calls `update(null)` and comments that it could pass the subject or a state value. `IObserver.update(Object)` accepts a payload, but there is no state getter for an observer to query, and `F16.update()` does not use the payload. A complete pull implementation would notify with the subject (or a change signal), expose a typed state-reading method on the subject, and have the observer query it. Passing `null` alone is not a usable pull notification.

## Examples in this repository

### Weather observers

Source: `src/main/java/com/learnings/observer/gitref/`

- `subjects/Weather` owns the current `WeatherType`, manages subscriptions, advances the weather, and notifies observers.
- `subjects/WeatherObserver` defines `update(WeatherType)`.
- `observers/Orcs` and `observers/Hobbits` react to the pushed weather value.
- `WeatherType` enumerates sunny, rainy, windy, and cold weather.
- `ObserverDemo` creates a `Weather` subject, subscribes both observers, and calls `timePasses()` four times.

### Air-traffic-control example

Source: `src/main/java/com/learnings/observer/educative/`

- `ISubject` defines registration, removal, and notification operations.
- `ControlTower` stores `IObserver` instances and notifies them.
- `F16` registers with the tower when constructed and attempts to unsubscribe when landing.
- `ObserverDemo` runs the example.

This second example is illustrative rather than production-ready: `ControlTower.removeObserver()` is empty, the notification currently passes `null`, and `run()` iterates 1,000 times without the commented delay. As a result, `F16.land()` does not actually remove the observer, and the loop does not model a five-minute interval.

## Run the examples

Requirements: JDK 24 and Maven.

```bash
mvn compile
java -cp target/classes com.learnings.observer.ObserverDemo
```

To run the air-traffic-control example instead:

```bash
java -cp target/classes com.learnings.observer.educative.ObserverDemo
```

## Key roles

| Pattern role | Weather example | Air-traffic-control example |
|---|---|---|
| Subject | `Weather` | `ControlTower` |
| Observer abstraction | `WeatherObserver` | `IObserver` |
| Concrete observers | `Orcs`, `Hobbits` | `F16` |
| Notification style | Pushes `WeatherType` | Currently passes `null`; pull is only discussed in a comment |
| Demo entry point | `com.learnings.observer.ObserverDemo` | `com.learnings.observer.educative.ObserverDemo` |
