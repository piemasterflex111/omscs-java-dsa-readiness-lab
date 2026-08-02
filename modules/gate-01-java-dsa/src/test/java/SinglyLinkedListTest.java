import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for SinglyLinkedList and Node.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the linked list.
 */
@DisplayName("SinglyLinkedList")
class SinglyLinkedListTest {

    @Test @DisplayName("Node constructor stores scaffold state")
    void nodeConstructor_notImplemented() {
        assertDoesNotThrow(() -> new Node<>(null));
    }

    @Test @DisplayName("SinglyLinkedList constructor creates an empty scaffold")
    void listConstructor_notImplemented() {
        assertDoesNotThrow(SinglyLinkedList<String>::new);
    }

    @Test @DisplayName("size - not yet implemented")
    void size_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, list::size);
    }

    @Test @DisplayName("isEmpty - not yet implemented")
    void isEmpty_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, list::isEmpty);
    }

    @Test @DisplayName("addFirst - not yet implemented")
    void addFirst_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, () -> list.addFirst("item"));
    }

    @Test @DisplayName("addLast - not yet implemented")
    void addLast_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, () -> list.addLast("item"));
    }

    @Test @DisplayName("indexOf - not yet implemented")
    void indexOf_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, () -> list.indexOf("item"));
    }

    @Test @DisplayName("get - not yet implemented")
    void get_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, () -> list.get(0));
    }

    @Test @DisplayName("contains - not yet implemented")
    void contains_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, () -> list.contains("item"));
    }

    @Test @DisplayName("removeFirst - not yet implemented")
    void removeFirst_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, list::removeFirst);
    }

    @Test @DisplayName("remove - not yet implemented")
    void remove_notImplemented() {
        var list = new SinglyLinkedList<String>();
        assertThrows(UnsupportedOperationException.class, () -> list.remove("item"));
    }
}