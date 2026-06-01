# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Run the application
sbt run

# Run all tests
sbt test

# Run a single test class
sbt "testOnly com.example.weed.WeederSpec"

# Run a single test method
sbt "testOnly com.example.weed.WeederSpec -- -z \"call the removeLocation callback\""

# Compile only
sbt compile
```

## Architecture

Scala 3.8.3, Apache Pekko Typed 1.3.0, SBT. Entry point is `Main.scala` (`@main def run()`).

**Design principle:** domain logic lives in plain Scala classes with no Pekko dependency. Pekko is used only for event stream plumbing. This makes business logic easy to test without any actor system setup.

**Domain classes** (`com.example.weed`):
- `Weed` / `Location` — core data objects. `Location` has an `Ordering` defined in its companion object (sorts by x then y) so it can be stored in a `TreeSet`.
- `WeedGenerator` — plain class with a `ScheduledExecutorService` timer. Fires every 3 seconds, generates a `Weed` at a random `Location` (x/y between 1–20), tracks active locations in a `mutable.TreeSet` (synchronized for thread safety), and hands the weed off via an `onWeed: Weed => Unit` callback.
- `Weeder` — plain class with an `onLocationRemoved` callback slot. Calls `exterminate` to remove a weed and notifies the generator to drop that location from its `TreeSet`.
- `WeedAppeared` — event wrapping a `Weed` and the `Instant` it appeared.

**Pekko actors** (`com.example.weed.event`):
- `WeedPublisher` — receives a `Weed` message, wraps it in `WeedAppeared` with the current timestamp, and publishes it to the Pekko `EventStream`.
- `WeedSubscriber` — subscribes to `WeedAppeared` on the `EventStream` and delegates to `Weeder.exterminate`.

**Wiring in `Main`:** `WeedGenerator` and `Weeder` are created outside the Pekko guardian. A `Promise[ActorRef[Weed]]` bridges the two worlds — the guardian fulfils it once `WeedPublisher` is spawned, and `Main` blocks on it before constructing `WeedGenerator` with the publisher's ref as its callback.

**Testing:** ScalaTest `AnyFlatSpec` with `Matchers`. Tests cover plain classes only — no actor system needed. `WeedGeneratorSpec` uses a short `Thread.sleep` to let the timer fire once before asserting.
