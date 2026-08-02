import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for HashMapLesson.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the corresponding hash map.
 */
@DisplayName("HashMapLesson")
class HashMapLessonTest {

    @Test @DisplayName("Entry constructor stores scaffold state")
    void entryConstructor_notImplemented() {
        assertDoesNotThrow(() -> new HashMapLesson.Entry<String, String>("key", "value", null));
    }

    @Test @DisplayName("custom-capacity constructor creates an empty scaffold")
    void hashMapConstructor_notImplemented() {
        assertDoesNotThrow(() -> new HashMapLesson<String, String>(16));
    }

    @Test @DisplayName("default constructor creates an empty scaffold")
    void hashMapDefaultConstructor_notImplemented() {
        assertDoesNotThrow(() -> new HashMapLesson<String, String>());
    }

    @Test @DisplayName("put - not yet implemented")
    void put_notImplemented() {
        var map = new HashMapLesson<String, String>();
        assertThrows(UnsupportedOperationException.class, () -> map.put("key", "value"));
    }

    @Test @DisplayName("get - not yet implemented")
    void get_notImplemented() {
        var map = new HashMapLesson<String, String>();
        assertThrows(UnsupportedOperationException.class, () -> map.get("key"));
    }

    @Test @DisplayName("containsKey - not yet implemented")
    void containsKey_notImplemented() {
        var map = new HashMapLesson<String, String>();
        assertThrows(UnsupportedOperationException.class, () -> map.containsKey("key"));
    }

    @Test @DisplayName("containsValue - not yet implemented")
    void containsValue_notImplemented() {
        var map = new HashMapLesson<String, String>();
        assertThrows(UnsupportedOperationException.class, () -> map.containsValue("value"));
    }

    @Test @DisplayName("remove - not yet implemented")
    void remove_notImplemented() {
        var map = new HashMapLesson<String, String>();
        assertThrows(UnsupportedOperationException.class, () -> map.remove("key"));
    }

    @Test @DisplayName("size - not yet implemented")
    void size_notImplemented() {
        var map = new HashMapLesson<String, String>();
        assertThrows(UnsupportedOperationException.class, () -> map.size());
    }

    @Test @DisplayName("isEmpty - not yet implemented")
    void isEmpty_notImplemented() {
        var map = new HashMapLesson<String, String>();
        assertThrows(UnsupportedOperationException.class, () -> map.isEmpty());
    }

    @Test @DisplayName("clear - not yet implemented")
    void clear_notImplemented() {
        var map = new HashMapLesson<String, String>();
        assertThrows(UnsupportedOperationException.class, () -> map.clear());
    }
}