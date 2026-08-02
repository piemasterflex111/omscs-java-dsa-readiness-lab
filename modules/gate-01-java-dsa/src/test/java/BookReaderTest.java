import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for BookReader.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the class.
 */
@DisplayName("BookReader")
class BookReaderTest {

    @Test @DisplayName("constructor creates a scaffold object")
    void constructor_notImplemented() {
        assertDoesNotThrow(() -> new BookReader("test"));
    }

    @Test @DisplayName("readDocumentation - not yet implemented")
    void readDocumentation_notImplemented() {
        var reader = new BookReader("test");
        assertThrows(UnsupportedOperationException.class, () -> reader.readDocumentation(null));
    }

    @Test @DisplayName("getReaderName - not yet implemented")
    void getReaderName_notImplemented() {
        var reader = new BookReader("test");
        assertThrows(UnsupportedOperationException.class, reader::getReaderName);
    }
}