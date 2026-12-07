package dev.toolkit;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;
@Service
public class OrderService {
    public record Request(String product, int quantity) {}
    public record Order(UUID id, Request request) {}
    public static class Conflict extends RuntimeException {}
    private final ConcurrentHashMap<String, Order> orders = new ConcurrentHashMap<>();
    public Order create(String key, Request request) {
        if (key == null || key.isBlank() || request == null || request.product() == null || request.product().isBlank() || request.quantity() <= 0) throw new IllegalArgumentException();
        return orders.compute(key, (k, existing) -> {
            if (existing == null) return new Order(UUID.randomUUID(), request);
            if (!existing.request().equals(request)) throw new Conflict();
            return existing;
        });
    }
}
