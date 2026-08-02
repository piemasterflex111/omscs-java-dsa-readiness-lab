import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for ArrayListOperations.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the ArrayList wrapper.
 */
@DisplayName("ArrayListOperations")
class ArrayListOperationsTest {

    private final ArrayListOperations sut = new ArrayListOperations();

    @Test @DisplayName("constructor creates an empty scaffold")
    void constructor_notImplemented() {
        assertDoesNotThrow(ArrayListOperations::new);
    }

    @Test @DisplayName("addItem - not yet implemented")
    void addItem_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.addItem("item"));
    }

    @Test @DisplayName("addItemAt - not yet implemented")
    void addItemAt_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.addItemAt(0, "item"));
    }

    @Test @DisplayName("removeItem - not yet implemented")
    void removeItem_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.removeItem("item"));
    }

    @Test @DisplayName("removeItemByIndex - not yet implemented")
    void removeItemByIndex_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.removeItemByIndex(0));
    }

    @Test @DisplayName("contains - not yet implemented")
    void contains_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.contains("item"));
    }

    @Test @DisplayName("getSize - not yet implemented")
    void getSize_notImplemented() {
        assertThrows(UnsupportedOperationException.class, sut::getSize);
    }

    @Test @DisplayName("get - not yet implemented")
    void get_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> sut.get(0));
    }
}