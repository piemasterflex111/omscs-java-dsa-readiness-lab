// TODO Student: Implement this exercise class (Day 1-2: Classes, Interfaces, Inheritance, Composition)

/**
 * BookReader — demonstrates a simple class that uses composition.
 * A BookReader has-a Documentation and reads it.
 */
public class BookReader {

    private String readerName;
    private Documentation currentDoc;  // Composition: BookReader has-a Documentation

    // TODO: Implement constructor
    public BookReader(String readerName) {
        this.readerName = readerName;
        this.currentDoc = null;
    }

    // TODO: Implement readDocumentation
    public String readDocumentation(Documentation doc) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement getReaderName
    public String getReaderName() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }
}