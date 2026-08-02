import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for BigOReview.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the corresponding algorithms.
 */
@DisplayName("BigOReview")
class BigOReviewTest {

    private final BigOReview sut = new BigOReview();

    @Test @DisplayName("power - not yet implemented")
    void power_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.power(0, 0));
    }

    @Test @DisplayName("sqrt - not yet implemented")
    void sqrt_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.sqrt(0));
    }

    @Test @DisplayName("isPrime - not yet implemented")
    void isPrime_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.isPrime(0));
    }

    @Test @DisplayName("countPrimes - not yet implemented")
    void countPrimes_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.countPrimes(0));
    }

    @Test @DisplayName("gcd - not yet implemented")
    void gcd_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.gcd(0, 0));
    }

    @Test @DisplayName("lcm - not yet implemented")
    void lcm_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.lcm(0, 0));
    }

    @Test @DisplayName("countSetBits - not yet implemented")
    void countSetBits_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.countSetBits(0));
    }

    @Test @DisplayName("powerSetSize - not yet implemented")
    void powerSetSize_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.powerSetSize(0));
    }

    @Test @DisplayName("mergeSortComparisons - not yet implemented")
    void mergeSortComparisons_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.mergeSortComparisons(0));
    }

    @Test @DisplayName("quickSortWorstComparisons - not yet implemented")
    void quickSortWorstComparisons_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.quickSortWorstComparisons(0));
    }

    @Test @DisplayName("getAmortizedPushCost - not yet implemented")
    void getAmortizedPushCost_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.getAmortizedPushCost());
    }

    @Test @DisplayName("logarithm - not yet implemented")
    void logarithm_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.logarithm(0, 2));
    }

    @Test @DisplayName("longestConsecutive - not yet implemented")
    void longestConsecutive_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.longestConsecutive(new int[]{}));
    }

    @Test @DisplayName("reverseInteger - not yet implemented")
    void reverseInteger_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.reverseInteger(0));
    }
}