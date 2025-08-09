package package1;

public class HtmlInvoiceFormatter implements InvoiceFormatter{

    @Override
    public void format(Invoice invoice) {
        System.out.println("<html><body>");
        System.out.println("<p>" + invoice.getQuantity() + "x " + invoice.getBook().getName() + " " + invoice.getBook().getPrice() + "$</p>");
        System.out.println("<p>Discount Rate: " + invoice.getDiscountRate() + "</p>");
        System.out.println("<p>Tax Rate: " + invoice.getTaxRate() + "</p>");
        System.out.println("<p>Total: " + invoice.getTotalPrice() + "</p>");
        System.out.println("</body></html>");
    }
}
