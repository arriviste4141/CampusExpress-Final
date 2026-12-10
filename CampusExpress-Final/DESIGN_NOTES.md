# Design Notes — CampusExpress Final System

**Name:** [your name] · **GitHub:** [username]

## Status (update at each tag)

- Provided tests passing: [__] / 59
- Tests I could not get to pass, and what I tried: [none / list]
- Line coverage of `src` (Run 'All Tests' with Coverage): [__] %

## Structure Decisions

For each component: what it does in CampusExpress, the structure you used, the
operation that made you choose it, and its Big-O for that operation.

| Component | Job in CampusExpress | Structure | Deciding operation | Big-O |
|---|---|---|---|---|
| `PackageStore` | | | | |
| `PriorityPackageQueue` | | | | |
| `HashPackageLookup` | | | | |
| `CampusGraph` | | | | |
| Sorters | | | | |
| `DeliveryScheduler` | | | | |
| `KnapsackSolver` | | | | |

## Routing (Week 8, now individual)

- Shortest path: Dijkstra with `MinPriorityQueue` as the frontier. Explain how you handle
  stale frontier entries: [ ]
- Spanning network: **Prim / Kruskal** (circle one). Why: [ ]

## Enhancement (Week 14)

- Option chosen: [A / B / C / D / E]
- What it does: [ ]
- Structure used and Big-O: [ ]
- Tests in `MyEnhancementTest`: [list test names]

## Looking back (Week 15)

- One decision I would change now, and why: [ ]
- What I know now that I didn't know in Week 1: [ ]
