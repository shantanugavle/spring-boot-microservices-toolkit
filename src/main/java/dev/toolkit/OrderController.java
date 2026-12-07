package dev.toolkit;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }
    @PostMapping
    public OrderService.Order create(@RequestHeader("Idempotency-Key") String key, @RequestBody OrderService.Request request) {
        try { return service.create(key, request); }
        catch (OrderService.Conflict e) { throw new ResponseStatusException(HttpStatus.CONFLICT, "Key already used for another request"); }
        catch (IllegalArgumentException e) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid order or key"); }
    }
}
