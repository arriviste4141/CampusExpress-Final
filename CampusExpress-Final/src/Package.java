// Package.java — provided, do not modify
public class Package implements Comparable<Package> {
    public final String trackingId;
    public final String destination;
    public final double weightKg;
    public final int priority;   // 1 = highest

    public Package(String trackingId, String destination, double weightKg, int priority) {
        this.trackingId = trackingId;
        this.destination = destination;
        this.weightKg = weightKg;
        this.priority = priority;
    }

    @Override
    public int compareTo(Package other) {
        return this.trackingId.compareTo(other.trackingId);
    }
}
