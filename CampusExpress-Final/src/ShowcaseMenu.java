// ShowcaseMenu.java — a console menu for the nine ShowcaseDemo sections.
// Pick sections in any order, run one again, or change the inputs (package ID,
// start building, cart capacity) live in class. It uses the same campus and packages
// as ShowcaseDemo, and every action goes through CampusExpressSystem (the facade).
// Drop it into src/ next to ShowcaseDemo.java. In IntelliJ, right-click it and pick
// Run 'ShowcaseMenu.main()'. It calls only the facade methods every student finishes.
// Type in the Run window. Press Enter at any prompt to accept the [default].
import java.util.List;
import java.util.Scanner;

public class ShowcaseMenu {

    // ---- Demo data (the same as ShowcaseDemo) ----
    private static final Object[][] PATHS = {
        {"Mailroom", "Admin", 120.0},
        {"Mailroom", "Library", 300.0},
        {"Admin", "Library", 150.0},
        {"Library", "Science Hall", 200.0},
        {"Admin", "Student Center", 400.0},
        {"Science Hall", "Student Center", 100.0},
        {"Student Center", "Dorm A", 250.0},
        {"Dorm A", "Dorm B", 80.0},
        {"Student Center", "Gym", 350.0},
    };

    private static Package[] incoming() {
        return new Package[] {
            new Package("PKG3001", "Dorm B", 2.5, 3),
            new Package("PKG1007", "Library", 1.2, 1),
            new Package("PKG4410", "Gym", 6.0, 4),
            new Package("PKG2002", "Science Hall", 3.4, 2),
            new Package("PKG1500", "Dorm A", 0.8, 1),
            new Package("PKG5123", "Admin", 4.1, 5),
            new Package("PKG2750", "Student Center", 2.0, 2),
            new Package("PKG3001", "Dorm B", 2.5, 3),   // duplicate on purpose
        };
    }

    private static final List<Delivery> REQUESTS = List.of(
        new Delivery("Library", 9.0, 10.0),
        new Delivery("Gym", 9.5, 11.0),
        new Delivery("Dorm A", 10.0, 10.5),
        new Delivery("Admin", 10.25, 12.0),
        new Delivery("Science Hall", 10.5, 11.5),
        new Delivery("Dorm B", 11.5, 12.5));

    // ---- State ----
    private static final Scanner in = new Scanner(System.in);
    private static CampusExpressSystem sys = new CampusExpressSystem();
    private static boolean mapLoaded = false;
    private static boolean packagesLoaded = false;

    public static void main(String[] args) {
        while (true) {
            printMenu();
            String choice = ask("Choose", "");
            if (choice == null) return;                    // input closed
            choice = choice.toUpperCase();
            switch (choice) {
                case "1": campusMap(); break;
                case "2": receivePackages(); break;
                case "3": idOrder(); break;
                case "4": findById(); break;
                case "5": route(); break;
                case "6": cheapestNetwork(); break;
                case "7": deliveryWindows(); break;
                case "8": cartLoad(); break;
                case "9": dispatch(); break;
                case "A": runAll(); break;
                case "R": reset(); System.out.println("Started over with an empty system."); break;
                case "Q": System.out.println("Bye."); return;
                case "":  break;
                default:  System.out.println("No option \"" + choice + "\". Pick 1-9, A, R or Q.");
            }
            pause();
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("============ CampusExpress Showcase ============");
        System.out.println("  1. Campus map                 (graph)");
        System.out.println("  2. Receive packages           (hash table check)");
        System.out.println("  3. Records in ID order        (AVL tree)");
        System.out.println("  4. Find by ID                 (hash table)");
        System.out.println("  5. Route for a package        (Dijkstra)");
        System.out.println("  6. Cheapest path network     (MST)");
        System.out.println("  7. Delivery windows           (greedy)");
        System.out.println("  8. Best cart load             (dynamic programming)");
        System.out.println("  9. Dispatch                   (heap)");
        System.out.println("  A. Run all nine in order (starts over)");
        System.out.println("  R. Reset   Q. Quit");
        System.out.println("  Map: " + (mapLoaded ? "loaded" : "not loaded")
                + "   Packages: " + sys.packageCount() + " received, "
                + sys.waitingForDispatch() + " waiting for dispatch");
    }

    // ---------------- Sections ----------------

    private static void campusMap() {
        heading("1. Campus map");
        if (mapLoaded) {
            System.out.println("Already loaded (adding the paths again would double them).");
        } else {
            for (Object[] p : PATHS) sys.addPath((String) p[0], (String) p[1], (Double) p[2]);
            mapLoaded = true;
        }
        for (Object[] p : PATHS) System.out.println("  " + p[0] + " - " + p[1] + "  " + p[2] + " m");
        System.out.println(PATHS.length + " two-way paths between 8 buildings.");
    }

    private static void receivePackages() {
        heading("2. Receive packages");
        if (packagesLoaded) System.out.println("(Already received, so expect every one to be a duplicate.)");
        for (Package p : incoming()) {
            boolean ok = sys.receivePackage(p);
            System.out.println("  " + p.trackingId + (ok ? "  received" : "  DUPLICATE, ignored"));
        }
        packagesLoaded = true;
        System.out.println("Distinct packages: " + sys.packageCount());
    }

    private static void idOrder() {
        needPackages();
        heading("3. Records in ID order (AVL tree)");
        for (Package p : sys.packagesInIdOrder()) System.out.println("  " + describe(p));
    }

    private static void findById() {
        needPackages();
        String id = ask("Tracking ID to find", "PKG2002");
        if (id == null) return;
        id = id.toUpperCase();
        heading("4. Find by ID (hash table)");
        Package found = sys.findPackage(id);
        System.out.println("  " + id + " -> " + (found == null ? "not found" : describe(found)));
    }

    private static void route() {
        needMap();
        needPackages();
        String from = ask("Start building", "Mailroom");
        if (from == null) return;
        String id = ask("Package to deliver", "PKG3001");
        if (id == null) return;
        id = id.toUpperCase();
        heading("5. Route for " + id + " from " + from + " (Dijkstra)");
        Package p = sys.findPackage(id);
        if (p == null) { System.out.println("  No package " + id + "."); return; }
        CampusGraph.PathResult r = sys.routeFor(from, id);
        if (r.path.isEmpty()) {
            System.out.println("  No route from " + from + " to " + p.destination
                    + ". Check the building name (it is case-sensitive).");
        } else {
            System.out.println("  " + String.join(" -> ", r.path) + "   (" + r.totalDistance + " m)");
        }
    }

    private static void cheapestNetwork() {
        needMap();
        heading("6. Cheapest path network (MST)");
        CampusGraph.SpanningResult mst = sys.cheapestNetwork();
        for (String[] e : mst.edges) System.out.println("  " + e[0] + " - " + e[1]);
        System.out.println("  total: " + mst.totalCost + " m");
    }

    private static void deliveryWindows() {
        heading("7. Delivery windows for one courier (greedy)");
        System.out.println("  Requested:");
        for (Delivery d : REQUESTS) System.out.println("    " + window(d));
        System.out.println("  Scheduled:");
        for (Delivery d : sys.planDeliveryWindows(REQUESTS)) System.out.println("    " + window(d));
    }

    private static void cartLoad() {
        needPackages();
        String cap = ask("Cart capacity in kg", "8");
        if (cap == null) return;
        int capacity;
        try {
            capacity = Integer.parseInt(cap);
        } catch (NumberFormatException e) {
            System.out.println("  \"" + cap + "\" isn't a whole number of kg.");
            return;
        }
        if (capacity < 0) { System.out.println("  Capacity can't be negative."); return; }
        heading("8. Best cart load under " + capacity + " kg (dynamic programming)");
        KnapsackSolver.TabulationResult load = sys.planCartLoad(capacity);
        for (Package p : load.chosen) System.out.println("  " + describe(p));
        System.out.println("  total value: " + load.optimalValue);
    }

    private static void dispatch() {
        needPackages();
        if (sys.waitingForDispatch() == 0) {
            heading("9. Dispatch order (heap)");
            System.out.println("  Nothing waiting. Everything has been dispatched (R starts over).");
            return;
        }
        String how = ask("Dispatch [N]ext one or [A]ll", "A");
        if (how == null) return;
        heading("9. Dispatch order (heap)");
        if (how.toUpperCase().startsWith("N")) {
            Package p = sys.dispatchNext();
            System.out.println("  Next: " + describe(p));
        } else {
            StringBuilder order = new StringBuilder();
            while (sys.waitingForDispatch() > 0) {
                Package p = sys.dispatchNext();
                order.append(p.trackingId).append("(p").append(p.priority).append(") ");
            }
            System.out.println("  " + order.toString().trim());
        }
        System.out.println("  Still waiting: " + sys.waitingForDispatch());
    }

    /** Runs all nine sections with the default inputs, from an empty system. */
    private static void runAll() {
        reset();
        campusMap();
        receivePackages();
        idOrder();
        heading("4. Find by ID (hash table)");
        Package found = sys.findPackage("PKG2002");
        System.out.println("  PKG2002 -> " + (found == null ? "not found" : describe(found)));
        System.out.println("  PKG9999 -> " + (sys.findPackage("PKG9999") == null ? "not found" : "FOUND?!"));
        heading("5. Route for PKG3001 from the Mailroom (Dijkstra)");
        CampusGraph.PathResult r = sys.routeFor("Mailroom", "PKG3001");
        System.out.println("  " + String.join(" -> ", r.path) + "   (" + r.totalDistance + " m)");
        cheapestNetwork();
        deliveryWindows();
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

    // ---------------- Helpers ----------------

    private static void reset() {
        sys = new CampusExpressSystem();
        mapLoaded = false;
        packagesLoaded = false;
    }

    /** Sections that need the map load it first, quietly. */
    private static void needMap() {
        if (!mapLoaded) {
            for (Object[] p : PATHS) sys.addPath((String) p[0], (String) p[1], (Double) p[2]);
            mapLoaded = true;
            System.out.println("(Loaded the campus map first.)");
        }
    }

    /** Sections that need packages receive them first, quietly. */
    private static void needPackages() {
        if (!packagesLoaded) {
            for (Package p : incoming()) sys.receivePackage(p);
            packagesLoaded = true;
            System.out.println("(Received the " + sys.packageCount() + " demo packages first.)");
        }
    }

    /** Prompts; Enter returns the default. Returns null if input has closed. */
    private static String ask(String prompt, String dflt) {
        System.out.print(prompt + (dflt.isEmpty() ? "" : " [" + dflt + "]") + ": ");
        if (!in.hasNextLine()) return null;
        String s = in.nextLine().trim();
        return s.isEmpty() ? dflt : s;
    }

    private static void pause() {
        System.out.print("\nPress Enter for the menu...");
        if (in.hasNextLine()) in.nextLine();
    }

    private static void heading(String s) { System.out.println(); System.out.println("== " + s + " =="); }

    private static String describe(Package p) {
        return p.trackingId + "  to " + p.destination + ", " + p.weightKg + " kg, priority " + p.priority;
    }

    private static String window(Delivery d) {
        return d.destination() + "  " + d.startHour() + "-" + d.endHour();
    }
}
