// TODO Student: Implement this exercise class (Day 3: Generics)
// This exercise introduces Java generics — parameterized types that enforce compile-time type safety.

/**
 * GenericBox — a simple generic container that holds exactly one value of type T.
 * Demonstrates how generics eliminate the need for casts and prevent runtime ClassCastException.
 *
 * Type parameter T is replaced with a concrete type when the class is instantiated,
 * e.g. new GenericBox<String>("hello").
 */
public class GenericBox<T> {

    // TODO: Declare a private field named 'content' of type T
    private T content;

    // TODO: Implement constructor that stores the value
    public GenericBox(T content) {
        this.content = content;
    }

    // TODO: Implement getContent — return the stored value
    public T getContent() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement setContent — replace the stored value
    public void setContent(T content) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * toString — returns a description of the box's content.
     * (This method is already complete — student does not need to change it.)
     */
    @Override
    public String toString() {
        return "GenericBox[content=" + content + "]";
    }
}
