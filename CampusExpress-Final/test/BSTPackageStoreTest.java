// BSTPackageStoreTest.java — PROVIDED, do not modify. Week 1.
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BSTPackageStoreTest {
    @Test
    void emptyStore_containsNothing() {
        BSTPackageStore<Integer> s = new BSTPackageStore<>();
        assertFalse(s.contains(7));
        assertEquals(0, s.size());
        assertEquals(List.of(), s.inOrder());
    }

    @Test
    void insertThenContains() {
        BSTPackageStore<Integer> s = new BSTPackageStore<>();
        s.insert(5); s.insert(2); s.insert(8);
        assertTrue(s.contains(2));
        assertTrue(s.contains(8));
        assertFalse(s.contains(6));
    }

    @Test
    void duplicatesAreIgnored_notCounted() {
        BSTPackageStore<Integer> s = new BSTPackageStore<>();
        s.insert(5); s.insert(5); s.insert(5);
        assertEquals(1, s.size());
        assertEquals(List.of(5), s.inOrder());
    }

    @Test
    void inOrder_isSorted() {
        BSTPackageStore<Integer> s = new BSTPackageStore<>();
        for (int x : new int[]{50, 30, 70, 20, 40, 60, 80}) s.insert(x);
        assertEquals(List.of(20, 30, 40, 50, 60, 70, 80), s.inOrder());
    }

    @Test
    void worksWithPackages_orderedByTrackingId() {
        BSTPackageStore<Package> s = new BSTPackageStore<>();
        s.insert(TestData.pkg("PKG300", 1));
        s.insert(TestData.pkg("PKG100", 5));
        s.insert(TestData.pkg("PKG200", 3));
        assertEquals(List.of("PKG100", "PKG200", "PKG300"), TestData.ids(s.inOrder()));
    }
}
