// CampusExpressSystemTest.java — PROVIDED, do not modify. The facade, end to end.
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CampusExpressSystemTest {
    private CampusExpressSystem withPackages() {
        CampusExpressSystem sys = new CampusExpressSystem();
        sys.receivePackage(new Package("PKG3", "Gym", 2.0, 3));
        sys.receivePackage(new Package("PKG1", "Library", 1.0, 2));
        sys.receivePackage(new Package("PKG2", "Dorm A", 3.0, 1));
        return sys;
    }

    @Test
    void receive_putsPackageInEveryStructure() {
        CampusExpressSystem sys = withPackages();
        assertEquals(3, sys.packageCount());
        assertNotNull(sys.findPackage("PKG2"));
        assertEquals(List.of("PKG1", "PKG2", "PKG3"), TestData.ids(sys.packagesInIdOrder()));
        assertEquals(3, sys.waitingForDispatch());
    }

    @Test
    void duplicateTrackingId_isRejected_everywhere() {
        CampusExpressSystem sys = withPackages();
        assertFalse(sys.receivePackage(new Package("PKG1", "Admin", 9.0, 1)));
        assertEquals(3, sys.packageCount());
        assertEquals(3, sys.packagesInIdOrder().size());
        assertEquals(3, sys.waitingForDispatch());
        assertEquals("Library", sys.findPackage("PKG1").destination, "the original must be kept");
    }

    @Test
    void unknownId_isNull() {
        assertNull(withPackages().findPackage("NOPE"));
    }

    @Test
    void dispatch_isByPriority() {
        CampusExpressSystem sys = withPackages();
        assertEquals("PKG2", sys.dispatchNext().trackingId);
        assertEquals("PKG1", sys.dispatchNext().trackingId);
        assertEquals("PKG3", sys.dispatchNext().trackingId);
        assertNull(sys.dispatchNext());
        assertEquals(0, sys.waitingForDispatch());
    }

    @Test
    void routeFor_usesThePackagesDestination() {
        CampusExpressSystem sys = withPackages();
        sys.addPath("Mailroom", "Library", 100);
        sys.addPath("Library", "Gym", 100);
        sys.addPath("Mailroom", "Gym", 500);
        CampusGraph.PathResult r = sys.routeFor("Mailroom", "PKG3");
        assertEquals(200.0, r.totalDistance, 1e-9);
        assertEquals(List.of("Mailroom", "Library", "Gym"), r.path);
    }

    @Test
    void routeFor_unknownPackage_isInfinite() {
        CampusGraph.PathResult r = withPackages().routeFor("Mailroom", "NOPE");
        assertEquals(Double.POSITIVE_INFINITY, r.totalDistance, 0);
        assertTrue(r.path.isEmpty());
    }

    @Test
    void cheapestNetwork_goesThroughTheGraph() {
        CampusExpressSystem sys = new CampusExpressSystem();
        sys.addPath("A", "B", 1);
        sys.addPath("B", "C", 1);
        sys.addPath("A", "C", 5);
        assertEquals(2.0, sys.cheapestNetwork().totalCost, 1e-9);
    }

    @Test
    void planDeliveryWindows_goesThroughTheScheduler() {
        List<Delivery> chosen = new CampusExpressSystem().planDeliveryWindows(List.of(
                new Delivery("A", 9, 10), new Delivery("B", 9.5, 10.5), new Delivery("C", 10, 11)));
        assertEquals(2, chosen.size());
    }

    @Test
    void planCartLoad_usesReceivedPackages() {
        // weights 2, 1, 3 kg; values 3, 4, 5 -> capacity 4 fits PKG1 + PKG2 (value 9)
        KnapsackSolver.TabulationResult r = withPackages().planCartLoad(4);
        assertEquals(9, r.optimalValue);
        assertEquals(List.of("PKG1", "PKG2"), TestData.ids(r.chosen));
    }
}
