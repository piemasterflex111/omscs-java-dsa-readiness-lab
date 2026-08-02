import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for LibraryCard.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the class.
 */
@DisplayName("LibraryCard")
class LibraryCardTest {

    @Test @DisplayName("constructor stores scaffold state")
    void constructor_notImplemented() {
        assertDoesNotThrow(() -> new LibraryCard("id", "subject", 2024));
    }

    @Test @DisplayName("getCardId - not yet implemented")
    void getCardId_notImplemented() {
        var card = new LibraryCard("id", "subject", 2024);
        assertThrows(UnsupportedOperationException.class, card::getCardId);
    }

    @Test @DisplayName("getSubject - not yet implemented")
    void getSubject_notImplemented() {
        var card = new LibraryCard("id", "subject", 2024);
        assertThrows(UnsupportedOperationException.class, card::getSubject);
    }

    @Test @DisplayName("getYearAdded - not yet implemented")
    void getYearAdded_notImplemented() {
        var card = new LibraryCard("id", "subject", 2024);
        assertThrows(UnsupportedOperationException.class, card::getYearAdded);
    }
}