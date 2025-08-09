package package1;

public class TextInvoiceFormatter implements InvoiceFormatter{
    @Override
    public void format(Invoice invoice) {
        System.out.println(invoice.getQuantity() + "x " + invoice.getBook().getName() + " " + invoice.getBook().getPrice() + "$");
        System.out.println("Discount Rate: " + invoice.getDiscountRate());
        System.out.println("Tax Rate: " + invoice.getTaxRate());
        System.out.println("Total Price: " + invoice.getTotalPrice());
    }
}
