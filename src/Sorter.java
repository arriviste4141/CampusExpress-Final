// Sorter.java — provided interface, do not modify
import java.util.Comparator;
import java.util.List;

public interface Sorter {
    void sort(List<Package> items, Comparator<Package> comparator);
}
