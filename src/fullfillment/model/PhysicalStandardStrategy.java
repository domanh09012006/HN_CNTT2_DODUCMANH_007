public class PhysicalStandardStrategy implements FulfillmentStrategy {
    @Override
    public void fulfill(OrderItem item, User customer) {
        System.out.println("Generating shipping label for standard delivery...");
        System.out.println("Deducting inventory for item: " + item.getProductId());
    }
}