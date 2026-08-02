// TODO Student: Implement this exercise class (Day 4: Linked Lists)
// This exercise introduces linked lists — a fundamental linear data structure
// where each element (node) contains data and a reference to the next node.
// Unlike arrays, linked lists allow O(1) insertion/removal at the head
// but require O(n) traversal to reach an arbitrary index.

/**
 * SinglyLinkedList — a from-scratch implementation of a singly-linked list.
 * Demonstrates insert-at-head, insert-at-tail, search, remove, size,
 * and traversal — the core operations of a linked list.
 *
 * Time complexity:
 *   - addFirst:     O(1)
 *   - addLast:      O(n) without tail pointer
 *   - indexOf:      O(n) — must traverse from head
 *   - contains:     O(n) — must traverse from head
 *   - remove:       O(n) — must traverse to find and unlink
 *   - toString:     O(n) — must visit every node
 */
public class SinglyLinkedList<E> {

    /** The first node in the list. Null when list is empty. */
    private Node<E> head;
    /** Number of nodes in the list. */
    private int size;

    // TODO: Implement no-arg constructor — initialize an empty list
    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // TODO: Implement size — return number of nodes
    public int size() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement isEmpty — returns true if list has no nodes
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement addFirst — insert a new node at the head of the list
    //   New node's next should point to the old head.
    //   Then update head to point to the new node.
    public void addFirst(E data) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement addLast — insert a new node at the tail of the list
    //   If empty, head becomes new node.
    //   Otherwise, traverse to the last node (where next == null)
    //   and set its next to the new node.
    public void addLast(E data) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement indexOf — find and return the index of the first node
    //   containing the given data (using equals), or -1 if not found.
    //   Traverse from head, comparing each node's data.
    public int indexOf(E data) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement get — return the data stored at the given index.
    //   Start at head, advance 'index' steps.
    //   Throw IndexOutOfBoundsException if index is out of range.
    public E get(int index) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement contains — returns true if any node has the given data
    public boolean contains(E data) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement removeFirst — remove and return the head node's data.
    //   Update head to head.next. If list becomes empty, head = null.
    public E removeFirst() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement remove — remove the first node containing the given data.
    //   If head matches, removed head. Otherwise, traverse and relink.
    //   Return true if a node was removed, false if data was not found.
    public boolean remove(E data) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * toString — returns a string like "10 -> 20 -> 30 -> null".
     * (This method is already complete. You do not need to change it.)
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<E> current = head;
        while (current != null) {
            sb.append(current.data).append(" -> ");
            current = current.next;
        }
        sb.append("null");
        return sb.toString();
    }
}