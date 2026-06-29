import java.util.HashMap;
import java.util.Map;

public class FulfillmentStrategyFactory {
    private final Map<String, FulfillmentStrategy> strategies = new HashMap<>();

    public FulfillmentStrategyFactory() {
        strategies.put("DIGITAL_COURSE", new DigitalCourseStrategy());
        strategies.put("PHYSICAL_STANDARD", new PhysicalStandardStrategy());
        strategies.put("PHYSICAL_FRAGILE", new PhysicalFragileStrategy());
    }

    public FulfillmentStrategy getStrategy(String productType) {
        FulfillmentStrategy strategy = strategies.get(productType);
        if (strategy == null) {
            throw new RuntimeException("Unsupported product type");
        }
        return strategy;
    }
}