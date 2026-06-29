public class PhysicalFragileStrategy implements FulfillmentStrategy {
    @Override
    public void fulfill(OrderItem item, User customer) {
        System.out.println("Applying special bubble wrap packaging...");
        System.out.println("Booking fragile courier...");
        System.out.println("Adding shipping insurance...");
    }
}