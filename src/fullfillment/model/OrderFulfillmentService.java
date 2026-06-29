public class OrderFulfillmentService {
    private final FulfillmentStrategyFactory strategyFactory = new FulfillmentStrategyFactory();

    public FulfillmentResult processOrder(Order order, User customer) {
        if (order.getPaymentStatus() != PaymentStatus.PAID) {
            throw new RuntimeException("Order is not paid yet");
        }
        for (OrderItem item : order.getItems()) {
            strategyFactory.getStrategy(item.getProductType()).fulfill(item, customer);
        }
        order.setStatus("FULFILLED");
        return new FulfillmentResult(order.getId(), "SUCCESS");
    }
}