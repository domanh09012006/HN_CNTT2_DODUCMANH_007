public class DigitalCourseStrategy implements FulfillmentStrategy {
    @Override
    public void fulfill(OrderItem item, User customer) {
        System.out.println("Granting access to course ID: " + item.getProductId());
        System.out.println("Sending email with login credentials to " + customer.getEmail());
    }
}