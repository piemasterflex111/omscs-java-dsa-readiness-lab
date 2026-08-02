import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for BigOAnalysis.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the corresponding algorithms.
 */
@DisplayName("BigOAnalysis")
class BigOAnalysisTest {

    private final BigOAnalysis sut = new BigOAnalysis();

    @Test @DisplayName("linearSearch - not yet implemented")
    void linearSearch_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.linearSearch(new int[]{}, 0));
    }

    @Test @DisplayName("binarySearch - not yet implemented")
    void binarySearch_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.binarySearch(new int[]{}, 0));
    }

    @Test @DisplayName("countPairs - not yet implemented")
    void countPairs_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.countPairs(new int[]{}, 0));
    }

    @Test @DisplayName("reverseString - not yet implemented")
    void reverseString_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.reverseString(""));
    }

    @Test @DisplayName("containsDuplicate - not yet implemented")
    void containsDuplicate_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.containsDuplicate(new int[]{}));
    }

    @Test @DisplayName("maxSubarraySum - not yet implemented")
    void maxSubarraySum_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.maxSubarraySum(new int[]{}));
    }

    @Test @DisplayName("countFrequencies - not yet implemented")
    void countFrequencies_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.countFrequencies(""));
    }

    @Test @DisplayName("fibonacci - not yet implemented")
    void fibonacci_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.fibonacci(0));
    }

    @Test @DisplayName("twoSum - not yet implemented")
    void twoSum_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.twoSum(new int[]{}, 0));
    }

    @Test @DisplayName("factorial - not yet implemented")
    void factorial_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.factorial(0));
    }

    @Test @DisplayName("isPalindrome - not yet implemented")
    void isPalindrome_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.isPalindrome(""));
    }

    @Test @DisplayName("mergeSorted - not yet implemented")
    void mergeSorted_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.mergeSorted(new int[]{}, new int[]{}));
    }

    @Test @DisplayName("rotateArray - not yet implemented")
    void rotateArray_notImplemented() {
        int[] arr = {1, 2, 3};
        assertThrows(UnsupportedOperationException.class, () -> sut.rotateArray(arr, 0));
    }

    @Test @DisplayName("isAnagram - not yet implemented")
    void isAnagram_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.isAnagram("", ""));
    }
}