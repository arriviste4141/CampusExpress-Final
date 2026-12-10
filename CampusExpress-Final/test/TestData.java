// TestData.java — PROVIDED test helper, do not modify.
import java.util.ArrayList;
import java.util.List;

final class TestData {
    private TestData() {}

    /** A package with just an ID and a priority (destination "Library", 1.0 kg). */
    static Package pkg(String id, int priority) {
        return new Package(id, "Library", 1.0, priority);
    }

    /** A package with ID, weight and priority — for knapsack tests. */
    static Package pkg(String id, double kg, int priority) {
        return new Package(id, "Library", kg, priority);
    }

    /** IDs as a list, in the order given. */
    static List<String> ids(List<Package> packages) {
        List<String> out = new ArrayList<>();
        for (Package p : packages) out.add(p.trackingId);
        return out;
    }
}
