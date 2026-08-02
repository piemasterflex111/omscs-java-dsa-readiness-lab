import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for NumberListOperations.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the methods.
 */
@DisplayName("NumberListOperations")
class NumberListOperationsTest {

    private final NumberListOperations sut = new NumberListOperations();

    @Test @DisplayName("constructor creates an empty scaffold")
    void constructor_notImplemented() {
        assertDoesNotThrow(NumberListOperations::new);
    }

    @Test @DisplayName("addNumber - not yet implemented")
    void addNumber_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.addNumber(1));
    }

    @Test @DisplayName("findMax - not yet implemented")
    void findMax_notImplemented() {
        assertThrows(UnsupportedOperationException.class, sut::findMax);
    }

    @Test @DisplayName("findMin - not yet implemented")
    void findMin_notImplemented() {
        assertThrows(UnsupportedOperationException.class, sut::findMin);
    }

    @Test @DisplayName("getTotal - not yet implemented")
    void getTotal_notImplemented() {
        assertThrows(UnsupportedOperationException.class, sut::getTotal);
    }

    @Test @DisplayName("getAverage - not yet implemented")
    void getAverage_notImplemented() {
        assertThrows(UnsupportedOperationException.class, sut::getAverage);
    }

    @Test @DisplayName("containsNumber - not yet implemented")
    void containsNumber_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.containsNumber(1));
    }

    @Test @DisplayName("removeNumber - not yet implemented")
    void removeNumber_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.removeNumber(1));
    }
}