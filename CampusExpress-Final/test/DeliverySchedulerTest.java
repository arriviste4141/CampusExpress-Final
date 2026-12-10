// DeliverySchedulerTest.java — PROVIDED, do not modify. Week 11.
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DeliverySchedulerTest {
    @Test
    void picksMaximumNonOverlappingWindows() {
        List<Delivery> requests = List.of(
                new Delivery("Long", 9.0, 13.0),
                new Delivery("A", 9.0, 10.0),
                new Delivery("B", 10.0, 11.0),
                new Delivery("Overlap", 10.5, 11.5),
                new Delivery("C", 11.0, 12.0));
        List<Delivery> chosen = DeliveryScheduler.selectMaxDeliveries(requests);
        List<String> names = new ArrayList<>();
        for (Delivery d : chosen) names.add(d.destination());
        assertEquals(List.of("A", "B", "C"), names);
    }

    @Test
    void touchingWindows_areAllowed() {
        List<Delivery> chosen = DeliveryScheduler.selectMaxDeliveries(List.of(
                new Delivery("X", 9.0, 10.0), new Delivery("Y", 10.0, 11.0)));
        assertEquals(2, chosen.size());
    }

    @Test
    void emptyRequestList() {
        assertTrue(DeliveryScheduler.selectMaxDeliveries(List.of()).isEmpty());
    }

    @Test
    void doesNotReorderCallersList() {
        List<Delivery> requests = new ArrayList<>(List.of(
                new Delivery("Late", 14.0, 15.0), new Delivery("Early", 8.0, 9.0)));
        DeliveryScheduler.selectMaxDeliveries(requests);
        assertEquals("Late", requests.get(0).destination());
    }
}
