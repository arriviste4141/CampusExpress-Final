# Benchmark Report — Week 14

**Name:** [your name] · **Machine:** [lab PC / laptop model] · **Java version:** [e.g. 21]

## 1. Results

Paste the full output of `EfficiencyBenchmark` here:

```
[paste table]
```

## 2. Predicted vs. measured

For each operation, which structure did theory say should win? Did it?

| Operation | Predicted winner (and why) | Measured winner at n = 100,000 | Match? |
|---|---|---|---|
| insert all | | | |
| lookup all by ID | | | |
| ordered traversal | | | |
| priority extraction | | | |

## 3. Growth check

Pick one row. When n went from 10,000 to 100,000 (×10), how much did the time grow?
What growth would O(n), O(n log n) and O(n²) predict? Which does your data look like?

[ ]

## 4. One surprise, explained

Describe one result you did not expect, and your best explanation for it. Possible
causes include the JIT warm-up, caches, the data itself (look at how priorities are
generated in `BenchmarkHarness.randomPackages`), or constant factors.

[ ]
