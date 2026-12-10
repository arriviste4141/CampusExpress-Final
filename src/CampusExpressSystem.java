// CampusExpressSystem.java — the facade. Week 13: finish every method.
// The rest of the program talks to this class, never to a structure directly.
// Each method is 1–5 lines: delegate to the right structure.
// Done when: CampusExpressSystemTest passes AND ShowcaseDemo runs cleanly.
import java.util.ArrayList;
import java.util.List;

public class CampusExpressSystem {
    private final PackageStore<Package> sortedStore = new AvlPackageStore<>();
    private final PriorityPackageQueue dispatchQueue = new PriorityPackageQueue();
    private final PackageLookup<String, Package> lookup = new HashPackageLookup<>(64);
    private final CampusGraph campus = new CampusGraph();

    // ---------------- Packages ----------------

    /**
     * Records a new package in every structure that needs it.
     * Returns false and changes nothing if this trackingId was already received.
     */
    public boolean receivePackage(Package p) {
        // TODO: reject duplicates first (which structure answers "seen this ID?" fastest?),
        // then add p to all three package structures.
        return false;
    }

    /** The package with this trackingId, or null. Expected O(1). */
    public Package findPackage(String trackingId) {
        // TODO
        return null;
    }

    /** How many distinct packages have been received. */
    public int packageCount() {
        // TODO
        return 0;
    }

    /** Every received package, sorted by trackingId. */
    public List<Package> packagesInIdOrder() {
        // TODO
        return new ArrayList<>();
    }

    /** Removes and returns the most urgent package waiting for dispatch, or null if none. */
    public Package dispatchNext() {
        // TODO
        return null;
    }

    /** How many packages are still waiting for dispatch. */
    public int waitingForDispatch() {
        // TODO
        return 0;
    }

    // ---------------- Campus map ----------------

    /** Adds a two-way path between buildings. */
    public void addPath(String buildingA, String buildingB, double meters) {
        // TODO
    }

    /**
     * Shortest route from a building to the destination of a package.
     * Unknown package: infinite distance and an empty path.
     */
    public CampusGraph.PathResult routeFor(String fromBuilding, String trackingId) {
        // TODO: look the package up, then route to its destination
        return new CampusGraph.PathResult(Double.POSITIVE_INFINITY, List.of());
    }

    /** The cheapest set of paths that still connects every building. */
    public CampusGraph.SpanningResult cheapestNetwork() {
        // TODO
        return new CampusGraph.SpanningResult(0, new ArrayList<>());
    }

    // ---------------- Planning ----------------

    /** The most delivery windows one courier can complete without overlap. */
    public List<Delivery> planDeliveryWindows(List<Delivery> requests) {
        // TODO
        return new ArrayList<>();
    }

    /** Best-value cart load from all received packages (in trackingId order) under capacityKg. */
    public KnapsackSolver.TabulationResult planCartLoad(int capacityKg) {
        // TODO
        return new KnapsackSolver.TabulationResult(0, new ArrayList<>());
    }
}
