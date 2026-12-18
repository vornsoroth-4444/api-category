package org.soroth.procuctapi.features.order;

import lombok.RequiredArgsConstructor;
import org.soroth.procuctapi.features.order.dto.CreateOrderRequest;
import org.soroth.procuctapi.features.order.dto.OrderResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/orders")
public class OrderRestController {
    private final OrderService orderService;

    @GetMapping
    public List<OrderResponse> getOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    public OrderResponse creatOrder(@RequestBody CreateOrderRequest request){
        return orderService.createOrder(request);
    }
}
