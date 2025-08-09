package package2;

public class PaymentProcessor {

    public void processPayment(Order order, Payment payment) {
        System.out.println("Processing payment of order: " + order.getName());
        System.out.println("Issuing payment for amount: " + order.getPrice());
        if (payment.getType().equalsIgnoreCase("VISA")) {
            System.out.println("Processing visa card payments...");
        } else if (payment.getType().equalsIgnoreCase("MASTER_CARD")) {
            System.out.println("Processing master card payments...");
        } else if (payment.getType().equalsIgnoreCase("AMERICAN_EXPRESS")) {
            System.out.println("Processing american express card payments...");
        } else {
            throw new UnsupportedOperationException("Un supported payment...");
        }
    }
}
