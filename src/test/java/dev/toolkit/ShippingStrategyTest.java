package dev.toolkit;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
class ShippingStrategyTest {
    @Test void interchangeableStrategies() { assertEquals(BigDecimal.valueOf(5), ShippingStrategy.standard().cost(2)); assertEquals(BigDecimal.valueOf(12), ShippingStrategy.express().cost(2)); }
}
