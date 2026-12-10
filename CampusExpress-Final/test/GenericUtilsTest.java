// GenericUtilsTest.java — PROVIDED, do not modify. Week 5.
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GenericUtilsTest {
    @Test
    void mergeTwoStores_resultIsSorted() {
        PackageStore<Integer> a = new AvlPackageStore<>();
        PackageStore<Integer> b = new BSTPackageStore<>();
        for (int x : new int[]{1, 4, 9}) a.insert(x);
        for (int x : new int[]{2, 3, 10}) b.insert(x);
        assertEquals(List.of(1, 2, 3, 4, 9, 10), GenericUtils.merge(a, b));
    }

    @Test
    void mergeWithEmptyStore() {
        PackageStore<Integer> a = new AvlPackageStore<>();
        PackageStore<Integer> b = new AvlPackageStore<>();
        b.insert(3); b.insert(1);
        assertEquals(List.of(1, 3), GenericUtils.merge(a, b));
    }

    @Test
    void mergePackageStores() {
        PackageStore<Package> a = new AvlPackageStore<>();
        PackageStore<Package> b = new AvlPackageStore<>();
        a.insert(TestData.pkg("PKG2", 1));
        b.insert(TestData.pkg("PKG1", 1));
        b.insert(TestData.pkg("PKG3", 1));
        assertEquals(List.of("PKG1", "PKG2", "PKG3"), TestData.ids(GenericUtils.merge(a, b)));
    }
}
