// PriorityPackageQueueTest.java — PROVIDED, do not modify. Week 2.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PriorityPackageQueueTest {
    @Test
    void extractOrder_mostUrgentFirst() {
        PriorityPackageQueue q = new PriorityPackageQueue();
        q.insert(TestData.pkg("A", 3));
        q.insert(TestData.pkg("B", 1));
        q.insert(TestData.pkg("C", 5));
        q.insert(TestData.pkg("D", 2));
        assertEquals("B", q.extractMin().trackingId);
        assertEquals("D", q.extractMin().trackingId);
        assertEquals("A", q.extractMin().trackingId);
        assertEquals("C", q.extractMin().trackingId);
        assertTrue(q.isEmpty());
    }

    @Test
    void extractFromEmpty_returnsNull() {
        assertNull(new PriorityPackageQueue().extractMin());
    }

    @Test
    void growsPastSixteen_andKeepsHeapOrder() {
        PriorityPackageQueue q = new PriorityPackageQueue();
        for (int i = 0; i < 100; i++) q.insert(TestData.pkg("P" + i, 100 - i));
        assertEquals(100, q.size());
        int last = Integer.MIN_VALUE;
        while (!q.isEmpty()) {
            int p = q.extractMin().priority;
            assertTrue(p >= last, "priorities must come out in non-decreasing order");
            last = p;
        }
    }

    @Test
    void sizeTracksInsertsAndExtracts() {
        PriorityPackageQueue q = new PriorityPackageQueue();
        q.insert(TestData.pkg("A", 1));
        q.insert(TestData.pkg("B", 2));
        q.extractMin();
        assertEquals(1, q.size());
    }
}
