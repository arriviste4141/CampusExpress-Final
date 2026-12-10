// GenericUtils.java — Week 5. BRING YOUR OWN: copy your method body in.
// Done when: GenericUtilsTest passes.
import java.util.ArrayList;
import java.util.List;

public class GenericUtils {
    // Merge the sorted contents of two PackageStores of a common (or related) type
    // into one combined, still-sorted List<T>. The wildcard bound lets callers pass
    // stores of T or any subtype of T.
    public static <T extends Comparable<T>> List<T> merge(
            PackageStore<? extends T> a, PackageStore<? extends T> b) {
        List<T> result = new ArrayList<>();
        // TODO
        return result;
    }
}
