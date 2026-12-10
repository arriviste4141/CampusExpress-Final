# Design Notes — CampusExpress Final System

**Name:** Dan Richard · **GitHub:** arriviste4141

## Status (update at each tag)

- Provided tests passing: 59 / 59
- Tests I could not get to pass, and what I tried: none
- Line coverage of `src` (Run 'All Tests' with Coverage): [64] %

## Structure Decisions

For each component: what it does in CampusExpress, the structure you used, the
operation that made you choose it, and its Big-O for that operation.

| Component | Job in CampusExpress | Structure | Deciding operation | Big-O |
|---|---|---|---|---|
| `PackageStore` | Stores and looks up campus packages by key/tracking ID | AVL tree (`AvlPackageStore`, alongside `BSTPackageStore` from earlier labs) | Ordered lookup, insert, and delete without worst-case skew | $O(\log n)$ worst case |
| `PriorityPackageQueue` | Orders packages by priority/urgency for dispatch | Binary min-heap (`PriorityQueue`) | Extracting the highest-priority / minimum item next | $O(\log n)$ `removeMin` / `add` ($O(1)$ peek) |
| `HashPackageLookup` | Fast direct lookup of package records by ID/key | Hash table | Direct key lookup when sorted order isn't needed | $O(1)$ expected |
| `CampusGraph` | Models campus buildings/stops and routes between them | Adjacency list | Iterating neighbors and running BFS, DFS, Dijkstra, and MST | $O(n + m)$ space and BFS/DFS |
| Sorters | Sorts lists/arrays of packages or records | Merge sort, Quicksort, and Heap sort | Guaranteed $O(n \log n)$ sorting and in-place/fast average sorting | $O(n \log n)$ ($O(n^2)$ worst case for Quicksort) |
| `DeliveryScheduler` | Schedules deliveries/tasks with constraints or deadlines | Priority/greedy scheduling logic | Picking the next valid/highest-priority delivery | $O(n \log n)$ |
| `KnapsackSolver` | Selects high-value package/load combinations within capacity | Dynamic programming table | Solving overlapping weight/capacity subproblems once | $O(n \cdot W)$ |

## Routing (Week 8, now individual)

- Shortest path: Dijkstra with `MinPriorityQueue` as the frontier. Explain how you handle
  stale frontier entries: When popping a node/distance entry from the min-priority queue, I skip/ignore it if its recorded distance is greater than the current best known distance `dist[u]` for that vertex (since a shorter path to `u` was already found and pushed later).
- Spanning network: **Prim** (or **Kruskal** — pick whichever your implementation uses; e.g., **Prim / Kruskal**). Why: Connects all campus stops with minimum total edge weight (`V - 1` edges, no cycles) across the whole network rather than minimizing distance from a single starting node like Dijkstra.

## Enhancement (Week 14)

- Option chosen: [A / B / C / D / E — fill in at v12-measured]
- What it does: [ ]
- Structure used and Big-O: [ ]
- Tests in `MyEnhancementTest`: [list test names]

## Looking back (Week 15)

- One decision I would change now, and why: [ ]
- What I know now that I didn't know in Week 1: [ ]