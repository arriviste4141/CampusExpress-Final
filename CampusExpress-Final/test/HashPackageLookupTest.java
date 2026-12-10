// HashPackageLookupTest.java — PROVIDED, do not modify. Week 4.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HashPackageLookupTest {
    @Test
    void putThenGet() {
        HashPackageLookup<String, String> h = new HashPackageLookup<>(8);
        h.put("PKG1", "Library"); h.put("PKG2", "Gym");
        assertEquals("Library", h.get("PKG1"));
        assertEquals("Gym", h.get("PKG2"));
        assertNull(h.get("PKG9"));
    }

    @Test
    void putExistingKey_updatesValue_sizeUnchanged() {
        HashPackageLookup<String, String> h = new HashPackageLookup<>(8);
        h.put("PKG1", "Library"); h.put("PKG1", "Admin");
        assertEquals("Admin", h.get("PKG1"));
        assertEquals(1, h.size());
    }

    @Test
    void remove_returnsValue_andForgetsKey() {
        HashPackageLookup<String, String> h = new HashPackageLookup<>(8);
        h.put("PKG1", "Library"); h.put("PKG2", "Gym");
        assertEquals("Library", h.remove("PKG1"));
        assertFalse(h.containsKey("PKG1"));
        assertTrue(h.containsKey("PKG2"));
        assertEquals(1, h.size());
        assertNull(h.remove("PKG1"));
    }

    @Test
    void resizing_keepsEveryEntry() {
        HashPackageLookup<String, String> h = new HashPackageLookup<>(4);
        for (int i = 0; i < 1000; i++) h.put("key" + i, "value" + i);
        assertEquals(1000, h.size());
        for (int i = 0; i < 1000; i++) assertEquals("value" + i, h.get("key" + i));
    }

    @Test
    void negativeHashCode_isHandled() {
        // "polygenelubricants".hashCode() is Integer.MIN_VALUE — Math.abs() can't fix that one.
        HashPackageLookup<String, String> h = new HashPackageLookup<>(16);
        h.put("polygenelubricants", "tricky");
        h.put("negative?", "also fine");
        assertEquals("tricky", h.get("polygenelubricants"));
        assertTrue(h.containsKey("negative?"));
    }

    @Test
    void collidingKeys_bothStored() {
        // "Aa" and "BB" have the same hashCode, so they always share a bucket.
        HashPackageLookup<String, String> h = new HashPackageLookup<>(8);
        h.put("Aa", "first"); h.put("BB", "second");
        assertEquals("first", h.get("Aa"));
        assertEquals("second", h.get("BB"));
        assertEquals("second", h.remove("BB"));
        assertEquals("first", h.get("Aa"));
    }
}
