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
        if (p == null || p.trackingId == null || lookup.containsKey(p.trackingId)) {
            return false;
        }
        lookup.put(p.trackingId, p);
        sortedStore.insert(p);
        dispatchQueue.insert(p);
        return true;
    }

    /** The package with this trackingId, or null. Expected O(1). */
    public Package findPackage(String trackingId) {
        if (trackingId == null) {
            return null;
        }
        return lookup.get(trackingId);
    }

    /** How many distinct packages have been received. */
    public int packageCount() {
        return lookup.size();
    }

    /** Every received package, sorted by trackingId. */
    public List<Package> packagesInIdOrder() {
        return sortedStore.inOrder();
    }

    /** Removes and returns the most urgent package waiting for dispatch, or null if none. */
    public Package dispatchNext() {
        return dispatchQueue.extractMin();
    }

    /** How many packages are still waiting for dispatch. */
    public int waitingForDispatch() {
        return dispatchQueue.size();
    }

    // ---------------- Campus map ----------------

    /** Adds a two-way path between buildings. */
    public void addPath(String buildingA, String buildingB, double meters) {
        campus.addEdge(buildingA, buildingB, meters);
    }

    /**
     * Shortest route from a building to the destination of a package.
     * Unknown package: infinite distance and an empty path.
     */
    public CampusGraph.PathResult routeFor(String fromBuilding, String trackingId) {
        Package pkg = findPackage(trackingId);
        if (pkg == null || pkg.destination == null) {
            return new CampusGraph.PathResult(Double.POSITIVE_INFINITY, List.of());
        }
        return campus.fastestRoute(fromBuilding, pkg.destination);
    }

    /** The cheapest set of paths that still connects every building. */
    public CampusGraph.SpanningResult cheapestNetwork() {
        return campus.minimumSpanningNetwork();
    }

    // ---------------- Planning ----------------

    /** The most delivery windows one courier can complete without overlap. */
    public List<Delivery> planDeliveryWindows(List<Delivery> requests) {
        return DeliveryScheduler.selectMaxDeliveries(requests);
    }

    /** Best-value cart load from all received packages (in trackingId order) under capacityKg. */
    public KnapsackSolver.TabulationResult planCartLoad(int capacityKg) {
        return KnapsackSolver.solveTabulation(packagesInIdOrder(), capacityKg);
    }
}