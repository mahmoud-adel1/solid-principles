package package1;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Java Masterclass", "Tim Buchalka", 2015, 50, 123);
        InvoiceFormatter invoiceFormatter = new TextInvoiceFormatter();
        Invoice invoice = new Invoice(book, 2, 0.1, 0.2,invoiceFormatter);
        invoice.printInvoice();
    }
}
