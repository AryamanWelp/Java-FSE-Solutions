/**
 * Exercise 2: Implementing the Factory Method Pattern
 *
 * Test class to demonstrate the creation of different document types
 * using the Factory Method pattern.
 */
public class FactoryMethodPatternTest {

    public static void main(String[] args) {
        System.out.println("===== FACTORY METHOD PATTERN TEST =====\n");

        // Create factories
        DocumentFactory wordFactory = new WordDocumentFactory();
        DocumentFactory pdfFactory = new PdfDocumentFactory();
        DocumentFactory excelFactory = new ExcelDocumentFactory();

        // Create documents using factories
        Document wordDoc = wordFactory.createDocument();
        Document pdfDoc = pdfFactory.createDocument();
        Document excelDoc = excelFactory.createDocument();

        // Demonstrate Word Document
        System.out.println("--- " + wordDoc.getDocumentType() + " ---");
        wordDoc.open();
        wordDoc.save();
        wordDoc.close();
        System.out.println();

        // Demonstrate PDF Document
        System.out.println("--- " + pdfDoc.getDocumentType() + " ---");
        pdfDoc.open();
        pdfDoc.save();
        pdfDoc.close();
        System.out.println();

        // Demonstrate Excel Document
        System.out.println("--- " + excelDoc.getDocumentType() + " ---");
        excelDoc.open();
        excelDoc.save();
        excelDoc.close();
        System.out.println();

        System.out.println("===== ALL DOCUMENTS CREATED SUCCESSFULLY =====");
        System.out.println("The Factory Method pattern allows us to create different");
        System.out.println("document types without specifying the exact class to instantiate.");
        System.out.println("Each factory encapsulates the creation logic for its document type.");
    }
}
