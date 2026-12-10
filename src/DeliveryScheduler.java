import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DeliveryScheduler {

    public static List<Delivery> selectMaxDeliveries(List<Delivery> requests) {
        List<Delivery> selected = new ArrayList<>();
        if (requests == null || requests.isEmpty()) {
            return selected;
        }

        List<Delivery> sorted = new ArrayList<>(requests);
        sorted.sort(
                Comparator.comparingDouble(Delivery::endHour)
                        .thenComparingDouble(Delivery::startHour)
        );

        double currentEnd = Double.NEGATIVE_INFINITY;
        for (Delivery d : sorted) {
            if (d == null) continue;
            if (d.startHour() >= currentEnd) {
                selected.add(d);
                currentEnd = d.endHour();
            }
        }

        return selected;
    }
}