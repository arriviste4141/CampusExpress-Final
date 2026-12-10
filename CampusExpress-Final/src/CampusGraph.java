// CampusGraph.java — Weeks 6 and 8, merged into one class for the final milestone.
// BRING YOUR OWN for Week 6 (addEdge, bfs, dfs).
// Weeks 7–8 were team weeks: fastestRoute and minimumSpanningNetwork must now be
// YOUR OWN code. If a teammate wrote them before, write them again yourself.
// Done when: CampusGraphTest passes.
import java.util.*;

public class CampusGraph {
    public static class Edge {
        public final String to;
        public final double weight;
        public Edge(String to, double weight) { this.to = to; this.weight = weight; }
    }

    /** Result of fastestRoute(): total distance and the stops in order (from ... to). */
    public static class PathResult {
        public final double totalDistance;
        public final List<String> path;
        public PathResult(double totalDistance, List<String> path) {
            this.totalDistance = totalDistance;
            this.path = path;
        }
    }

    /** Result of minimumSpanningNetwork(): total cost and the chosen {from, to} edges. */
    public static class SpanningResult {
        public final double totalCost;
        public final List<String[]> edges;
        public SpanningResult(double totalCost, List<String[]> edges) {
            this.totalCost = totalCost;
            this.edges = edges;
        }
    }

    // LinkedHashMap keeps buildings in the order they were added (predictable output).
    private final Map<String, List<Edge>> adjacency = new LinkedHashMap<>();

    public void addNode(String name) {
        adjacency.putIfAbsent(name, new ArrayList<>());
    }

    public void addEdge(String from, String to, double weight) {
        // TODO: add edge in both directions (undirected campus paths); create nodes if missing
    }

    public List<Edge> neighbors(String node) {
        return adjacency.getOrDefault(node, Collections.emptyList());
    }

    /** Provided in the final milestone — do not modify. */
    public Set<String> nodes() { return Collections.unmodifiableSet(adjacency.keySet()); }

    // ---------------- Week 6 ----------------

    public List<String> bfs(String start, int maxHops) {
        // TODO: standard BFS using a queue; stop expanding past maxHops (Integer.MAX_VALUE = unlimited).
        // Visit neighbors in the order neighbors() returns them. Unknown start: empty list.
        return new ArrayList<>();
    }

    public List<String> dfs(String start) {
        // TODO: standard DFS, recursive or with an explicit stack
        return new ArrayList<>();
    }

    // ---------------- Week 8 (now individual) ----------------

    /**
     * Dijkstra's algorithm. Use the provided MinPriorityQueue as the frontier
     * (you'll need a small Comparable class holding a building and its distance).
     * Unreachable or unknown building: Double.POSITIVE_INFINITY and an empty path.
     * Route to yourself: distance 0, path [from].
     */
    public PathResult fastestRoute(String from, String to) {
        // TODO
        return new PathResult(Double.POSITIVE_INFINITY, Collections.emptyList());
    }

    /**
     * Prim's or Kruskal's — either is acceptable; document your choice in DESIGN_NOTES.md.
     * Each undirected edge appears once in the result, as {from, to}.
     */
    public SpanningResult minimumSpanningNetwork() {
        // TODO
        return new SpanningResult(0, new ArrayList<>());
    }
}
