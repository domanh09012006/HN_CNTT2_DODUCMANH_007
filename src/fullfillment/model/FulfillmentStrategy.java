public interface FulfillmentStrategy {
    void fulfill(OrderItem item, User customer);
}