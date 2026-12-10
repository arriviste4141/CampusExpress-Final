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
        List<? extends T> left = (a == null) ? List.of() : a.inOrder();
        List<? extends T> right = (b == null) ? List.of() : b.inOrder();

        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            T itemA = left.get(i);
            T itemB = right.get(j);
            if (itemA.compareTo(itemB) <= 0) {
                result.add(itemA);
                i++;
            } else {
                result.add(itemB);
                j++;
            }
        }

        while (i < left.size()) {
            result.add(left.get(i++));
        }
        while (j < right.size()) {
            result.add(right.get(j++));
        }

        return result;
    }
}
