package package1;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Solid Principle Book", "John Doe", 2015, 50, "123456");
        Invoice invoice = new Invoice(book, 2, 0.1, 0.2);
        InvoicePrinter invoicePrinter = new InvoicePrinter(invoice);
        invoicePrinter.print();
        InvoicePersistence invoicePersistence = new InvoicePersistence();
        invoicePersistence.saveToFile();
    }
}
