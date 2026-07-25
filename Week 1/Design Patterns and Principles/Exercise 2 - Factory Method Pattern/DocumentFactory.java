/**
 * Abstract Factory class — DocumentFactory
 * 
 * Uses the Factory Method pattern: subclasses decide which Document to instantiate.
 */
public abstract class DocumentFactory {

    /**
     * Factory Method — subclasses must override this to create the specific document type.
     *
     * @return A new Document instance.
     */
    public abstract Document createDocument();
}
