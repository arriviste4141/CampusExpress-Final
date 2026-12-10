// ShowcaseDemo.java — PROVIDED in the final milestone, do not modify.
// Run this during your Week 15 showcase. Every line goes through the facade,
// so it only works when your whole system works.
import java.util.List;

public class ShowcaseDemo {
    public static void main(String[] args) {
        CampusExpressSystem sys = new CampusExpressSystem();

        heading("1. Campus map");
        sys.addPath("Mailroom", "Admin", 120);
        sys.addPath("Mailroom", "Library", 300);
        sys.addPath("Admin", "Library", 150);
        sys.addPath("Library", "Science Hall", 200);
        sys.addPath("Admin", "Student Center", 400);
        sys.addPath("Science Hall", "Student Center", 100);
        sys.addPath("Student Center", "Dorm A", 250);
        sys.addPath("Dorm A", "Dorm B", 80);
        sys.addPath("Student Center", "Gym", 350);
        System.out.println("9 two-way paths between 8 buildings.");

        heading("2. Receive packages");
        Package[] incoming = {
            new Package("PKG3001", "Dorm B", 2.5, 3),
            new Package("PKG1007", "Library", 1.2, 1),
            new Package("PKG4410", "Gym", 6.0, 4),
            new Package("PKG2002", "Science Hall", 3.4, 2),
            new Package("PKG1500", "Dorm A", 0.8, 1),
            new Package("PKG5123", "Admin", 4.1, 5),
            new Package("PKG2750", "Student Center", 2.0, 2),
            new Package("PKG3001", "Dorm B", 2.5, 3),   // duplicate on purpose
        };
        for (Package p : incoming) {
            boolean ok = sys.receivePackage(p);
            System.out.println("  " + p.trackingId + (ok ? "  received" : "  DUPLICATE, ignored"));
        }
        System.out.println("Distinct packages: " + sys.packageCount());

        heading("3. Records in ID order (AVL tree)");
        for (Package p : sys.packagesInIdOrder()) System.out.println("  " + describe(p));

        heading("4. Find by ID (hash table)");
        Package found = sys.findPackage("PKG2002");
        System.out.println("  PKG2002 -> " + (found == null ? "not found" : describe(found)));
        System.out.println("  PKG9999 -> " + (sys.findPackage("PKG9999") == null ? "not found" : "FOUND?!"));

        heading("5. Route for PKG3001 from the Mailroom (Dijkstra)");
        CampusGraph.PathResult r = sys.routeFor("Mailroom", "PKG3001");
        System.out.println("  " + String.join(" -> ", r.path) + "   (" + r.totalDistance + " m)");

        heading("6. Cheapest path network (MST)");
        CampusGraph.SpanningResult mst = sys.cheapestNetwork();
        for (String[] e : mst.edges) System.out.println("  " + e[0] + " - " + e[1]);
        System.out.println("  total: " + mst.totalCost + " m");

        heading("7. Delivery windows for one courier (greedy)");
        List<Delivery> requests = List.of(
            new Delivery("Library", 9.0, 10.0),
            new Delivery("Gym", 9.5, 11.0),
            new Delivery("Dorm A", 10.0, 10.5),
            new Delivery("Admin", 10.25, 12.0),
            new Delivery("Science Hall", 10.5, 11.5),
            new Delivery("Dorm B", 11.5, 12.5));
        for (Delivery d : sys.planDeliveryWindows(requests)) {
            System.out.println("  " + d.destination() + "  " + d.startHour() + "-" + d.endHour());
        }

        heading("8. Best cart load under 8 kg (dynamic programming)");
        KnapsackSolver.TabulationResult load = sys.planCartLoad(8);
        for (Package p : load.chosen) System.out.println("  " + describe(p));
        System.out.println("  total value: " + load.optimalValue);

        heading("9. Dispatch order (heap)");
        StringBuilder order = new StringBuilder();
        while (sys.waitingForDispatch() > 0) {
            Package p = sys.dispatchNext();
            order.append(p.trackingId).append("(p").append(p.priority).append(") ");
        }
        System.out.println("  " + order.toString().trim());
    }

    private static void heading(String s) { System.out.println(); System.out.println("== " + s + " =="); }

    private static String describe(Package p) {
        return p.trackingId + "  to " + p.destination + ", " + p.weightKg + " kg, priority " + p.priority;
    }
}
