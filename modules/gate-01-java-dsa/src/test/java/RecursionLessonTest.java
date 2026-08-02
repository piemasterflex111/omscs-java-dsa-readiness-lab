import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for RecursionLesson.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the corresponding algorithms.
 */
@DisplayName("RecursionLesson")
class RecursionLessonTest {

    @Test @DisplayName("factorial - not yet implemented")
    void factorial_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.factorial(0));
    }

    @Test @DisplayName("fibonacci - not yet implemented")
    void fibonacci_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.fibonacci(0));
    }

    @Test @DisplayName("sum - not yet implemented")
    void sum_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.sum(new int[]{}, 0));
    }

    @Test @DisplayName("binarySearch - not yet implemented")
    void binarySearch_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.binarySearch(new int[]{}, 0));
    }

    @Test @DisplayName("reverse - not yet implemented")
    void reverse_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.reverse(""));
    }

    @Test @DisplayName("power - not yet implemented")
    void power_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.power(0, 0));
    }

    @Test @DisplayName("countDown - not yet implemented")
    void countDown_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.countDown(0));
    }

    @Test @DisplayName("countDownHelper - not yet implemented")
    void countDownHelper_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.countDownHelper(0));
    }

    @Test @DisplayName("stringPermutations - not yet implemented")
    void stringPermutations_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> RecursionLesson.stringPermutations(""));
    }
}