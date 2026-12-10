// CampusGraphTest.java — PROVIDED, do not modify. Weeks 6 and 8.
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class CampusGraphTest {
    /** A - B (1), A - C (4), B - C (2), C - D (1), D - E (5); F is on its own. */
    private CampusGraph sample() {
        CampusGraph g = new CampusGraph();
        g.addEdge("A", "B", 1);
        g.addEdge("A", "C", 4);
        g.addEdge("B", "C", 2);
        g.addEdge("C", "D", 1);
        g.addEdge("D", "E", 5);
        g.addNode("F");
        return g;
    }

    @Test
    void addEdge_isTwoWay() {
        CampusGraph g = new CampusGraph();
        g.addEdge("X", "Y", 3);
        assertEquals("Y", g.neighbors("X").get(0).to);
        assertEquals("X", g.neighbors("Y").get(0).to);
    }

    @Test
    void bfs_visitsByDistanceInHops() {
        assertEquals(List.of("A", "B", "C", "D", "E"), sample().bfs("A", Integer.MAX_VALUE));
    }

    @Test
    void bfs_respectsMaxHops() {
        assertEquals(List.of("A", "B", "C"), sample().bfs("A", 1));
        assertEquals(List.of("A"), sample().bfs("A", 0));
    }

    @Test
    void dfs_reachesEveryConnectedBuilding_once() {
        List<String> order = sample().dfs("A");
        assertEquals("A", order.get(0));
        assertEquals(5, order.size());
        assertEquals(Set.of("A", "B", "C", "D", "E"), new HashSet<>(order));
    }

    @Test
    void fastestRoute_prefersShorterTotal_notFewerHops() {
        CampusGraph.PathResult r = sample().fastestRoute("A", "D");
        assertEquals(4.0, r.totalDistance, 1e-9);           // A-B-C-D = 1+2+1, not A-C-D = 5
        assertEquals(List.of("A", "B", "C", "D"), r.path);
    }

    @Test
    void fastestRoute_toSelf_isZero() {
        CampusGraph.PathResult r = sample().fastestRoute("C", "C");
        assertEquals(0.0, r.totalDistance, 1e-9);
        assertEquals(List.of("C"), r.path);
    }

    @Test
    void fastestRoute_unreachable_isInfinite_withEmptyPath() {
        CampusGraph.PathResult r = sample().fastestRoute("A", "F");
        assertEquals(Double.POSITIVE_INFINITY, r.totalDistance, 0);
        assertTrue(r.path.isEmpty());
    }

    @Test
    void minimumSpanningNetwork_connectsAllWithLeastCost() {
        CampusGraph g = sample();
        CampusGraph.SpanningResult mst = g.minimumSpanningNetwork();
        assertEquals(9.0, mst.totalCost, 1e-9);              // 1 + 2 + 1 + 5
        assertEquals(4, mst.edges.size());                    // 5 connected buildings need 4 edges
    }
}
