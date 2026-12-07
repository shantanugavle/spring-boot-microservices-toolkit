package dev.toolkit;
import java.math.BigDecimal;
@FunctionalInterface
public interface ShippingStrategy {
    BigDecimal cost(int quantity);
    static ShippingStrategy standard() { return quantity -> BigDecimal.valueOf(5); }
    static ShippingStrategy express() { return quantity -> BigDecimal.valueOf(10).add(BigDecimal.valueOf(quantity)); }
}
