import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for Documentation and LibraryCard.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the classes.
 */
@DisplayName("Documentation")
class DocumentationTest {

    @Test @DisplayName("Documentation constructor stores scaffold state")
    void constructor_notImplemented() {
        assertDoesNotThrow(() -> new Documentation("title", null));
    }

    @Test @DisplayName("Documentation.getTitle - not yet implemented")
    void getTitle_notImplemented() {
        var doc = new Documentation("title", null);
        assertThrows(UnsupportedOperationException.class, doc::getTitle);
    }

    @Test @DisplayName("Documentation.getCatalogEntry - not yet implemented")
    void getCatalogEntry_notImplemented() {
        var doc = new Documentation("title", null);
        assertThrows(UnsupportedOperationException.class, doc::getCatalogEntry);
    }
}