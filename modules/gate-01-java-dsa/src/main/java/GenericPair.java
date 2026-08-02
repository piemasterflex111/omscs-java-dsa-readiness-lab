/** Student exercise: a pair with two generic type parameters. */
public class GenericPair<T, U> {
    private T first;
    private U second;

    public GenericPair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    public U getSecond() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    public void swap() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    @Override
    public String toString() {
        return "GenericPair[first=" + first + ", second=" + second + "]";
    }
}
