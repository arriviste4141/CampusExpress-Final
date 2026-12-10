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

    private static class NodeCost implements Comparable<NodeCost> {
        final String node;
        final double cost;
        NodeCost(String node, double cost) {
            this.node = node;
            this.cost = cost;
        }
        @Override
        public int compareTo(NodeCost other) {
            return Double.compare(this.cost, other.cost);
        }
    }

    private static class PrimEdge implements Comparable<PrimEdge> {
        final String from;
        final String to;
        final double weight;
        PrimEdge(String from, String to, double weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
        @Override
        public int compareTo(PrimEdge other) {
            return Double.compare(this.weight, other.weight);
        }
    }

    // LinkedHashMap keeps buildings in the order they were added (predictable output).
    private final Map<String, List<Edge>> adjacency = new LinkedHashMap<>();

    public void addNode(String name) {
        adjacency.putIfAbsent(name, new ArrayList<>());
    }

    public void addEdge(String from, String to, double weight) {
        if (from == null || to == null) return;
        addNode(from);
        addNode(to);
        adjacency.get(from).add(new Edge(to, weight));
        adjacency.get(to).add(new Edge(from, weight));
    }

    public List<Edge> neighbors(String node) {
        return adjacency.getOrDefault(node, Collections.emptyList());
    }

    /** Provided in the final milestone — do not modify. */
    public Set<String> nodes() { return Collections.unmodifiableSet(adjacency.keySet()); }

    // ---------------- Week 6 ----------------

    public List<String> bfs(String start, int maxHops) {
        List<String> visitedOrder = new ArrayList<>();
        if (start == null || !adjacency.containsKey(start) || maxHops < 0) {
            return visitedOrder;
        }

        Map<String, Integer> depth = new HashMap<>();
        Queue<String> queue = new ArrayDeque<>();

        depth.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            visitedOrder.add(current);
            int currentDepth = depth.get(current);

            if (currentDepth >= maxHops) {
                continue;
            }

            for (Edge edge : neighbors(current)) {
                if (!depth.containsKey(edge.to)) {
                    depth.put(edge.to, currentDepth + 1);
                    queue.add(edge.to);
                }
            }
        }

        return visitedOrder;
    }

    public List<String> dfs(String start) {
        List<String> visitedOrder = new ArrayList<>();
        if (start == null || !adjacency.containsKey(start)) {
            return visitedOrder;
        }

        Set<String> visited = new HashSet<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            String current = stack.pop();
            if (!visited.add(current)) {
                continue;
            }
            visitedOrder.add(current);

            List<Edge> adj = neighbors(current);
            for (int i = adj.size() - 1; i >= 0; i--) {
                String next = adj.get(i).to;
                if (!visited.contains(next)) {
                    stack.push(next);
                }
            }
        }

        return visitedOrder;
    }

    // ---------------- Week 8 (now individual) ----------------

    /**
     * Dijkstra's algorithm. Use the provided MinPriorityQueue as the frontier
     * (you'll need a small Comparable class holding a building and its distance).
     * Unreachable or unknown building: Double.POSITIVE_INFINITY and an empty path.
     * Route to yourself: distance 0, path [from].
     */
    public PathResult fastestRoute(String from, String to) {
        if (from == null || to == null || !adjacency.containsKey(from) || !adjacency.containsKey(to)) {
            return new PathResult(Double.POSITIVE_INFINITY, Collections.emptyList());
        }
        if (from.equals(to)) {
            return new PathResult(0.0, List.of(from));
        }

        Map<String, Double> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        MinPriorityQueue<NodeCost> pq = new MinPriorityQueue<>();

        for (String node : adjacency.keySet()) {
            dist.put(node, Double.POSITIVE_INFINITY);
        }
        dist.put(from, 0.0);
        pq.insert(new NodeCost(from, 0.0));

        while (!pq.isEmpty()) {
            NodeCost current = pq.extractMin();
            if (current.cost > dist.get(current.node)) {
                continue;
            }
            if (current.node.equals(to)) {
                break;
            }

            for (Edge edge : neighbors(current.node)) {
                double nextDist = current.cost + edge.weight;
                if (nextDist < dist.get(edge.to)) {
                    dist.put(edge.to, nextDist);
                    prev.put(edge.to, current.node);
                    pq.insert(new NodeCost(edge.to, nextDist));
                }
            }
        }

        double total = dist.get(to);
        if (Double.isInfinite(total)) {
            return new PathResult(Double.POSITIVE_INFINITY, Collections.emptyList());
        }

        LinkedList<String> path = new LinkedList<>();
        String step = to;
        while (step != null) {
            path.addFirst(step);
            if (step.equals(from)) break;
            step = prev.get(step);
        }

        return new PathResult(total, path);
    }

    /**
     * Prim's or Kruskal's — either is acceptable; document your choice in DESIGN_NOTES.md.
     * Each undirected edge appears once in the result, as {from, to}.
     */
    public SpanningResult minimumSpanningNetwork() {
        List<String[]> chosenEdges = new ArrayList<>();
        double totalCost = 0.0;
        if (adjacency.isEmpty()) {
            return new SpanningResult(0.0, chosenEdges);
        }

        Set<String> inTree = new HashSet<>();
        MinPriorityQueue<PrimEdge> pq = new MinPriorityQueue<>();

        String start = adjacency.keySet().iterator().next();
        inTree.add(start);
        for (Edge e : neighbors(start)) {
            pq.insert(new PrimEdge(start, e.to, e.weight));
        }

        while (!pq.isEmpty() && inTree.size() < adjacency.size()) {
            PrimEdge candidate = pq.extractMin();
            if (inTree.contains(candidate.to)) {
                continue;
            }

            inTree.add(candidate.to);
            chosenEdges.add(new String[]{candidate.from, candidate.to});
            totalCost += candidate.weight;

            for (Edge e : neighbors(candidate.to)) {
                if (!inTree.contains(e.to)) {
                    pq.insert(new PrimEdge(candidate.to, e.to, e.weight));
                }
            }
        }

        return new SpanningResult(totalCost, chosenEdges);
    }
}