/**
 * Student exercise: generic LIFO stack backed by SinglyLinkedList.
 *
 * <p>Implement every TODO without changing the public API. Record the
 * time complexity of each operation in EVIDENCE.md.</p>
 */
public class Stack<E> {
    private SinglyLinkedList<E> list;
    private int size;

    public Stack() {
        this.list = new SinglyLinkedList<>();
        this.size = 0;
    }

    public void push(E data) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    public E pop() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    public E peek() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    public int size() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    @Override
    public String toString() {
        return "[" + list.toString().replace(" -> ", ", ") + "]";
    }
}
