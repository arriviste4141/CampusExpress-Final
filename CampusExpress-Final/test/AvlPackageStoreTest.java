// AvlPackageStoreTest.java — PROVIDED, do not modify. Week 2.
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AvlPackageStoreTest {
    @Test
    void insertIntoEmptyStore_thenContainsIt() {
        AvlPackageStore<Integer> store = new AvlPackageStore<>();
        store.insert(5);
        assertTrue(store.contains(5));
    }

    @Test
    void containsOnEmptyStore_isFalse() {
        assertFalse(new AvlPackageStore<Integer>().contains(1));
    }

    @Test
    void sequentialInserts_remainBalanced() {
        AvlPackageStore<Integer> store = new AvlPackageStore<>();
        for (int i = 0; i < 1000; i++) store.insert(i);
        assertTrue(store.isBalanced());
        assertEquals(1000, store.size());
    }

    @Test
    void descendingInserts_remainBalanced() {
        AvlPackageStore<Integer> store = new AvlPackageStore<>();
        for (int i = 1000; i > 0; i--) store.insert(i);
        assertTrue(store.isBalanced());
    }

    @Test
    void zigZagInserts_needDoubleRotations_andStayBalanced() {
        AvlPackageStore<Integer> store = new AvlPackageStore<>();
        for (int x : new int[]{30, 10, 20, 50, 40, 5, 7, 45, 47}) store.insert(x);
        assertTrue(store.isBalanced());
        assertEquals(List.of(5, 7, 10, 20, 30, 40, 45, 47, 50), store.inOrder());
    }

    @Test
    void duplicateKey_isIgnored() {
        AvlPackageStore<Integer> store = new AvlPackageStore<>();
        store.insert(9); store.insert(9);
        assertEquals(1, store.size());
    }

    @Test
    void inOrder_isSortedAfterManyInserts() {
        AvlPackageStore<Integer> store = new AvlPackageStore<>();
        List<Integer> expected = new ArrayList<>();
        for (int i = 0; i < 500; i++) { store.insert((i * 37) % 500); expected.add(i); }
        assertEquals(expected, store.inOrder());
    }
}
