/**
 * Exercise 2: Implementing the Factory Method Pattern
 *
 * Document interface — the product interface in the Factory Method pattern.
 * All document types must implement this interface.
 */
public interface Document {

    /** Opens the document. */
    void open();

    /** Saves the document. */
    void save();

    /** Closes the document. */
    void close();

    /** Returns the document type. */
    String getDocumentType();
}
