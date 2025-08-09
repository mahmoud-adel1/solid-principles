package package2;

public class Customer implements UserManagement, SubscriptionNotificationService{
    private String name;
    private String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


    @Override
    public void updateUserProfile(Customer customer) {
        System.out.println("Updating user profile " + customer.getName() + "... ");
    }

    @Override
    public void changePassword(Customer customer, String newPassword) {
        System.out.println("Updating user " + customer.getName());
    }

    @Override
    public void subscribeToNewProductsAvailability() {
        System.out.println("Subscribing to new products availability");
    }

    @Override
    public void subscribeToSMSNotification() {
        System.out.println("Subscribing to SMS notification");
    }
}
