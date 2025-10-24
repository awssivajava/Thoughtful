import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PackageSorterTest {

    @Test
    @DisplayName("Standard package – under all limits")
    void standard() {
        assertEquals("STANDARD", PackageSorter.sort(10, 10, 10, 5));
    }

    @Test
    @DisplayName("Bulky only – dimension == 150 cm")
    void bulkyOnly() {
        assertEquals("SPECIAL", PackageSorter.sort(150, 1, 1, 1));
    }

    @Test
    @DisplayName("Heavy only – mass == 20 kg")
    void heavyOnly() {
        assertEquals("SPECIAL", PackageSorter.sort(10, 10, 10, 20));
    }

    @Test
    @DisplayName("Both bulky and heavy – rejected")
    void rejected() {
        assertEquals("REJECTED", PackageSorter.sort(100, 100, 100, 25));
    }

    @ParameterizedTest(name = "volume=1_000_000 → SPECIAL (bulky)")
    @CsvSource({
        "100, 100, 100, 10",
        "50,  200, 100, 5"
    })
    void volumeBoundary(double w, double h, double l, double m) {
        assertEquals("SPECIAL", PackageSorter.sort(w, h, l, m));
    }

    @ParameterizedTest(name = "just under limits → STANDARD")
    @CsvSource({
        "99.9, 99.9, 99.9, 19.9",
        "149,  149,  149,  19.9"
    })
    void justUnderLimits(double w, double h, double l, double m) {
        assertEquals("STANDARD", PackageSorter.sort(w, h, l, m));
    }

    @Test
    @DisplayName("Negative dimension throws IllegalArgumentException")
    void negativeDimension() {
        assertThrows(IllegalArgumentException.class,
                () -> PackageSorter.sort(-1, 10, 10, 10));
    }

    @Test
    @DisplayName("Negative mass throws IllegalArgumentException")
    void negativeMass() {
        assertThrows(IllegalArgumentException.class,
                () -> PackageSorter.sort(10, 10, 10, -5));
    }

    @Test
    @DisplayName("Zero values are allowed (edge of boundary)")
    void zeroValues() {
        assertEquals("STANDARD", PackageSorter.sort(0, 0, 0, 0)); // 0 volume, 0 mass
    }
}
