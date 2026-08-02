// TODO Student: Implement this exercise class (Day 1-2: Classes, Interfaces, Inheritance, Composition)

/**
 * Documentation exercise — demonstrates class definition with composition.
 * This file is a student exercise scaffold with TODO methods.
 */
public class Documentation {

    private String title;
    private LibraryCard catalogEntry;  // Composition: Documentation has-a LibraryCard

    // TODO: Implement constructor initializing title and catalogEntry
    public Documentation(String title, LibraryCard catalogEntry) {
        this.title = title;
        this.catalogEntry = catalogEntry;
    }

    // TODO: Implement getTitle
    public String getTitle() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement getCatalogEntry
    public LibraryCard getCatalogEntry() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }
}