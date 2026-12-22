# Optium Core

Shared core library for [Optium](https://github.com/passingthekey/optium-paper) Paper plugins.

Published on Maven Central as `io.github.passingthekey:optium-core`.

```yaml
libraries:
  - io.github.passingthekey:optium-core:1.2.1
```

## API

| Type | Description |
|---|---|
| `OptiumCore` | Entry point: `init(Plugin)` starts the shared runtime hooks, `newEngine(OptiumConfig)` creates an optimization engine. |
| `OptiumConfig` | Configuration schema: defaults, JSON load/save, validation and accessors for every tuning option. |
| `OptimizationEngine` | Smooths tick-time samples and produces a `TuningPlan` (view/simulation distances, reduction steps, pacing multiplier). |
| `AdaptivePolicy` | The adaptive state machine: retreat/recovery thresholds, sample counters and distance bounds. |
| `TickWindow` | Rolling average used to smooth tick-time samples. |
| `TuningPlan` | Immutable plan record with `reduce(original, minimum, step)`, `scaleTicks(ticks)` and `isThrottled()`. |

## Usage

```java
OptiumCore.init(this);
OptiumConfig config = OptiumConfig.load(getDataFolder().toPath().resolve("optium.json"));
OptimizationEngine engine = OptiumCore.newEngine(config);

TuningPlan plan = engine.sample(Bukkit.getAverageTickTime());
world.setViewDistance(plan.viewDistance());
world.setSimulationDistance(plan.simulationDistance());
```

## Related

- [optium-paper](https://github.com/passingthekey/optium-paper) — Paper platform adapter that consumes this library.

## License

MIT — see [LICENSE](LICENSE).
