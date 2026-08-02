// TODO Student: Implement this exercise class (Day 3: Arrays and ArrayList)
// This exercise introduces Java collections — ArrayList as a resizable array and its common operations.

import java.util.ArrayList;

/**
 * ArrayListOperations — a utility class that exercises common ArrayList operations.
 * Demonstrates adding, removing, searching, iterating, and modifying dynamic collections.
 */
public class ArrayListOperations {

    // TODO: Declare a private field 'items' typed as ArrayList<String>
    private ArrayList<String> items;

    // TODO: Implement constructor — initialize the list
    public ArrayListOperations() {
        this.items = new ArrayList<>();
    }

    // TODO: Implement addItem — append an item to the list
    public void addItem(String item) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement addItemAt — insert an item at a specific index
    public void addItemAt(int index, String item) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement removeItem — remove the first occurrence of an item
    public boolean removeItem(String item) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement removeItemByIndex — remove item at a specific index
    public String removeItemByIndex(int index) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement contains — return true if the list contains an item
    public boolean contains(String item) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement getSize — return number of items in the list
    public int getSize() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement get — return item at given index
    public String get(int index) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * toString — returns a comma-separated listing of the items.
     * (Already complete.)
     */
    @Override
    public String toString() {
        return "ArrayListOperations[" + items + "]";
    }
}
