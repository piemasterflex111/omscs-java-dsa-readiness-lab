import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for Stack and Queue.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the data structures.
 */
@DisplayName("Stack and Queue")
class StackQueueTest {

    // ---- Stack tests ----

    @Test @DisplayName("Stack constructor creates an empty scaffold")
    void stackConstructor_notImplemented() {
        assertDoesNotThrow(Stack<String>::new);
    }

    @Test @DisplayName("Stack push - not yet implemented")
    void stackPush_notImplemented() {
        var stack = new Stack<String>();
        assertThrows(UnsupportedOperationException.class, () -> stack.push("item"));
    }

    @Test @DisplayName("Stack pop - not yet implemented")
    void stackPop_notImplemented() {
        var stack = new Stack<String>();
        assertThrows(UnsupportedOperationException.class, stack::pop);
    }

    @Test @DisplayName("Stack peek - not yet implemented")
    void stackPeek_notImplemented() {
        var stack = new Stack<String>();
        assertThrows(UnsupportedOperationException.class, stack::peek);
    }

    @Test @DisplayName("Stack isEmpty - not yet implemented")
    void stackIsEmpty_notImplemented() {
        var stack = new Stack<String>();
        assertThrows(UnsupportedOperationException.class, stack::isEmpty);
    }

    @Test @DisplayName("Stack size - not yet implemented")
    void stackSize_notImplemented() {
        var stack = new Stack<String>();
        assertThrows(UnsupportedOperationException.class, stack::size);
    }

    // ---- Queue tests ----

    @Test @DisplayName("Queue constructor creates an empty scaffold")
    void queueConstructor_notImplemented() {
        assertDoesNotThrow(Queue<String>::new);
    }

    @Test @DisplayName("Queue enqueue - not yet implemented")
    void queueEnqueue_notImplemented() {
        var queue = new Queue<String>();
        assertThrows(UnsupportedOperationException.class, () -> queue.enqueue("item"));
    }

    @Test @DisplayName("Queue dequeue - not yet implemented")
    void queueDequeue_notImplemented() {
        var queue = new Queue<String>();
        assertThrows(UnsupportedOperationException.class, queue::dequeue);
    }

    @Test @DisplayName("Queue peek - not yet implemented")
    void queuePeek_notImplemented() {
        var queue = new Queue<String>();
        assertThrows(UnsupportedOperationException.class, queue::peek);
    }

    @Test @DisplayName("Queue isEmpty - not yet implemented")
    void queueIsEmpty_notImplemented() {
        var queue = new Queue<String>();
        assertThrows(UnsupportedOperationException.class, queue::isEmpty);
    }

    @Test @DisplayName("Queue size - not yet implemented")
    void queueSize_notImplemented() {
        var queue = new Queue<String>();
        assertThrows(UnsupportedOperationException.class, queue::size);
    }
}