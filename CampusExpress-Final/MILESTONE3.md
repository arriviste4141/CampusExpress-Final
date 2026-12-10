# CampusExpress — Milestone 3: Final System

**CSC230 Data Structures · Fall 2026 · Weeks 13–15 · Individual · 150 points**

You have built CampusExpress one structure at a time. In this last milestone you put
**every piece into one working system that is entirely yours**, measure it, improve it,
and show it off.

> **Everything in Milestone 3 is individual.** There are no team portions. The former
> team weeks (7–8 and 13–15) are now solo. If a teammate wrote any of your Week 7–8 code
> (testing, Dijkstra, MST), you write that part again yourself. Talking through ideas
> with classmates is fine; sharing code is not.

---

## At a glance

| Week | Theme | You finish with | Git tag | Points |
|---|---|---|---|---|
| 13 | **Assemble & verify** | All provided tests passing; the facade complete | `v11-assembled` | 60 |
| 14 | **Measure & improve** | `EfficiencyBenchmark` + report; one enhancement with tests | `v12-measured` | 50 |
| 15 | **Reflect & show** | Ethics review, final design notes, live showcase | `final` | 40 |

Due dates: Week 13 tag by **[date, time]** · Week 14 tag by **[date, time]** ·
`final` tag by **[date, time]** · Showcase on **[date]**.

---

## What's in the `CampusExpress-Final` folder

| File | Status | What it is |
|---|---|---|
| `Package`, `PackageStore`, `PackageLookup`, `Sorter`, `Delivery`, `RecursionDepthTracker` | provided — do not modify | Same as earlier weeks |
| `MinPriorityQueue` | provided — do not modify | Generic heap. Use it as Dijkstra's frontier |
| `BenchmarkHarness` | provided — do not modify | Fair timing: fixed seed, warm-up, median |
| `ShowcaseDemo` | provided — do not modify | The program you run at your showcase |
| `BSTPackageStore`, `AvlPackageStore`, `PriorityPackageQueue`, `HashPackageLookup`, `GenericUtils`, `CampusGraph`, `MergeSorter`, `QuickSorter`, `HeapSorter`, `SearchUtils`, `DeliveryScheduler`, `KnapsackSolver` | **bring your own** | Skeletons. Copy in your method bodies from Weeks 1–12 |
| `CampusExpressSystem` | **yours — Week 13** | The facade. Finish every method |
| `EfficiencyBenchmark` | **yours — Week 14** | One example row is done; you write the rest |
| `test/*Test.java` | provided — do not modify | **Your definition of done** |
| `test/MyEnhancementTest.java` | **yours — Week 14** | Tests for your enhancement |
| `DESIGN_NOTES.md`, `BENCHMARK_REPORT.md`, `ETHICS_REVIEW.md` | **yours** | Write-up templates |

Small changes from earlier weeks, made so everything fits together:

- `CampusGraph` now contains the Week 8 methods, with `PathResult` and `SpanningResult` as nested classes.
- `PriorityPackageQueue` has a provided `size()` method.
- `KnapsackSolver` has provided `weightOf()` and `valueOf()`. If your Week 12 code
  computed weight or value another way, switch it to call these.
- JaCoCo and Maven are gone. Use IntelliJ's built-in **Run with Coverage** instead.
- The optional Python bridge has been dropped.

---

## Setup (do this on day one of Week 13)

1. In IntelliJ, open your repo `csc230-<username>` and choose **Git ▸ Pull** (or
   **Update Project**). The new `CampusExpress-Final` folder appears.
2. **File ▸ Open** and choose the `CampusExpress-Final` folder. Open it in a new window
   if asked.
   - If IntelliJ says **"Unregistered VCS root detected,"** click **Add root** so commits
     still go to your repo.
   - If it asks for an SDK, pick JDK 17 or newer.
   - If `junit.jupiter` shows in red, click **Fix** (or open **Project Structure ▸
     Libraries** and let IntelliJ download it).
3. Open the run menu at the top right. You should see **All Tests**, **ShowcaseDemo**,
   **EfficiencyBenchmark** and **BenchmarkHarness**.
4. Run **All Tests**. Most tests fail. That's expected: the skeletons are empty.
   Your job this week is to turn them green.

---

## Week 13 — Assemble & verify (60 points)

**Goal:** every provided test passes, and `ShowcaseDemo` runs cleanly.

1. **Bring in your code, one class at a time.** Work in the order of the table below.
   Each class depends only on the ones above it.
   For each class: right-click the file ▸ **Compare With…** ▸ pick your earlier version
   in your repo, then copy your method bodies across. Run that class's test before
   moving on.

   | Order | Class | Test that proves it |
   |---|---|---|
   | 1 | `BSTPackageStore` | `BSTPackageStoreTest` |
   | 2 | `AvlPackageStore` | `AvlPackageStoreTest` |
   | 3 | `PriorityPackageQueue` | `PriorityPackageQueueTest` |
   | 4 | `HashPackageLookup` | `HashPackageLookupTest` |
   | 5 | `GenericUtils` | `GenericUtilsTest` |
   | 6 | `CampusGraph` (Week 6 part) | `CampusGraphTest` — the BFS/DFS tests |
   | 7 | `CampusGraph` (Week 8 part, **your own code**) | `CampusGraphTest` — route and MST tests |
   | 8 | `MergeSorter`, `QuickSorter`, `HeapSorter` | `SorterTest` |
   | 9 | `SearchUtils` | `SearchUtilsTest` |
   | 10 | `DeliveryScheduler` | `DeliverySchedulerTest` |
   | 11 | `KnapsackSolver` | `KnapsackSolverTest` |
   | 12 | `CampusExpressSystem` | `CampusExpressSystemTest` |

2. **Some tests are stricter than earlier weeks.** Watch for these:
   - `SorterTest` sorts **100,000 already-sorted** packages. A quicksort that always uses
     the first element as its pivot will crash with `StackOverflowError`. Fix it with a
     median-of-three pivot, and recurse on the smaller side.
   - `HashPackageLookupTest` uses a key whose `hashCode()` is `Integer.MIN_VALUE`.
     `Math.abs()` of that is still negative. Use `Math.floorMod`.
   - `CampusGraphTest` checks that an unreachable building gives an infinite distance
     and an empty path.
   - `CampusExpressSystemTest` checks that a duplicate tracking ID changes **nothing**,
     in **any** structure.
3. **Finish the facade.** Every method in `CampusExpressSystem` is 1–5 lines: hand the
   work to the right structure. Ask yourself which structure answers each question fastest.
4. **Run `ShowcaseDemo`.** Every section should print sensible results. Packages should
   come out in ID order in section 3 and in priority order in section 9, and the
   duplicate should be ignored.
5. **Check coverage.** Right-click the `test` folder ▸ **More Run/Debug ▸ Run 'All Tests'
   with Coverage**. Record the line coverage for `src` in `DESIGN_NOTES.md`.
6. Commit, push, and tag **`v11-assembled`** (**Git ▸ New Tag…**, then push tags).

**If you are stuck on one class,** you may use a classmate's *explanation*, the textbook,
or office hours. You may **not** paste in someone else's code. Write down in
`DESIGN_NOTES.md` any test you could not get to pass, and what you tried.

| Week 13 rubric | Points |
|---|---|
| Provided tests passing (scaled: passing ÷ total × 40) | 40 |
| Facade complete; `ShowcaseDemo` runs cleanly | 10 |
| Dijkstra and MST are your own; algorithm choice explained in `DESIGN_NOTES.md` | 10 |

---

## Week 14 — Measure & improve (50 points)

### Part A: Efficiency benchmark (20 points)

Finish `EfficiencyBenchmark.java`. Copy the worked example (AVL insert) for every row:

| Section | Rows (structures) |
|---|---|
| insert all | `AvlPackageStore` ✔ (done), `BSTPackageStore`, `HashPackageLookup`, `PriorityPackageQueue` |
| lookup all by ID | `AvlPackageStore.contains`, `HashPackageLookup.get`, binary search on a sorted list |
| ordered traversal | `AvlPackageStore.inOrder`, hash values sorted with `MergeSorter` |
| priority extraction | `PriorityPackageQueue` (insert all, then extract all), `MergeSorter` by priority |

Rules for fair timing:
- Every measurement goes through `BenchmarkHarness.medianNanos` or `medianSortNanos`.
  Never time a single run.
- Build anything you **aren't** measuring *outside* the timed lambda.
- Use `BenchmarkHarness.randomPackages(n, BenchmarkHarness.SEED)` so everyone's data
  is the same.

### Part B: Benchmark report (15 points)

Fill in `BENCHMARK_REPORT.md`: paste your table and compare it with the Big-O
predictions. **Explain at least one result that surprised you.** A surprise is not a
failure; it's the most interesting paragraph you'll write.

### Part C: One enhancement, with tests (15 points)

Pick **one**. Add at least **3 tests** to `MyEnhancementTest.java`. The provided tests
must still pass.

| Option | What it adds | Difficulty |
|---|---|---|
| **A. Closed-path routing** | `routeAvoiding(fromBuilding, trackingId, closedBuilding)`: shortest route that does not pass through a closed building | ★☆☆ |
| **B. Destination index** | `packagesFor(building)`: every package for one building, in expected O(1) per lookup. Keep a second `HashPackageLookup<String, List<Package>>` | ★☆☆ |
| **C. Priority-aware scheduler** | A second scheduler that never drops a priority-1 delivery, even if that means fewer total deliveries. This pairs well with your ethics review | ★★☆ |
| **D. Deliver & forget** | `markDelivered(trackingId)` removes a package from the hash lookup **and** the AVL tree. You'll write AVL delete with rebalancing | ★★★ |
| **E. Your own idea** | Anything that uses a structure from this course in a new way. Get it approved by **[date]** | — |

Describe your enhancement in `DESIGN_NOTES.md`: what it does, which structure it uses,
and its Big-O.

Commit, push, tag **`v12-measured`**.

---

## Week 15 — Reflect & show (40 points)

### Ethics review (15 points)

Fill in `ETHICS_REVIEW.md` about **your own** `DeliveryScheduler`. Earliest-finish-time
greedy maximizes the *number* of deliveries. Who does that leave out? Find a plausible,
concrete case in **your** code: a building, a time of day, a kind of package. Then
propose a change and say what it would cost.

### Final design notes (10 points)

Complete `DESIGN_NOTES.md`: one **Structure Decision** per component, which choice you'd
change now, and your coverage number.

### Showcase (15 points)

Each showcase is **[N] minutes** and has four parts. This is the same format as the
Foundations Checkpoint demo.

1. **Tests passing.** Run **All Tests**; show the green bar.
2. **A live trace.** Pick one structure and walk through one operation (an AVL rotation,
   a heap sift-down, one Dijkstra step).
3. **A facade run-through.** Run `ShowcaseDemo` and narrate what each section proves.
4. **One Structure Decision.** Explain one choice, and what you'd lose with the alternative.

Commit, push, tag **`final`**. Anything pushed after the `final` tag is not graded.

---

## Total: 150 points

| Week | Part | Points |
|---|---|---|
| 13 | Tests passing (scaled) | 40 |
| 13 | Facade + showcase demo runs | 10 |
| 13 | Own routing code, explained | 10 |
| 14 | Efficiency benchmark | 20 |
| 14 | Benchmark report | 15 |
| 14 | Enhancement + 3 tests | 15 |
| 15 | Ethics review | 15 |
| 15 | Final design notes | 10 |
| 15 | Showcase | 15 |
| | **Total** | **150** |
