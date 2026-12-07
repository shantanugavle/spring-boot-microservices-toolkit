package dev.toolkit;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class OrderServiceTest {
    @Test void replayReturnsSameOrder() { var s = new OrderService(); var r = new OrderService.Request("book", 1); assertEquals(s.create("key", r), s.create("key", r)); }
    @Test void changedPayloadConflicts() { var s = new OrderService(); s.create("key", new OrderService.Request("book", 1)); assertThrows(OrderService.Conflict.class, () -> s.create("key", new OrderService.Request("book", 2))); }
    @Test void invalidQuantityRejected() { assertThrows(IllegalArgumentException.class, () -> new OrderService().create("key", new OrderService.Request("book", 0))); }
    @Test void concurrentReplaysShareId() { var s = new OrderService(); var r = new OrderService.Request("book", 1); assertEquals(1L, java.util.stream.IntStream.range(0,100).parallel().mapToObj(i -> s.create("key", r).id()).distinct().count()); }
}
