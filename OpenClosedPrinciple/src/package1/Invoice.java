package package1;

public class Invoice {
    private Book book;
    private int quantity;
    private double discountRate;
    private double taxRate;
    private double totalPrice;
    private InvoiceFormatter invoiceFormatter;

    public Invoice(Book book, int quantity, double discountRate, double taxRate, InvoiceFormatter invoiceFormatter) {
        this.book = book;
        this.quantity = quantity;
        this.discountRate = discountRate;
        this.taxRate = taxRate;
        this.totalPrice = this.calculateTotal();
        this.invoiceFormatter = invoiceFormatter;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public InvoiceFormatter getInvoiceFormatter() {
        return invoiceFormatter;
    }

    public void setInvoiceFormatter(InvoiceFormatter invoiceFormatter) {
        this.invoiceFormatter = invoiceFormatter;
    }

    public double calculateTotal() {
        double price = ((this.book.getPrice() - (this.book.getPrice()*this.discountRate) ) * this.quantity );
        return price * (1+taxRate);
    }

    public void printInvoice() {
        invoiceFormatter.format(this);
    }

}
