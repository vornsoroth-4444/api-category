package org.soroth.procuctapi.features.order;

import org.soroth.procuctapi.features.order.dto.CreateOrderRequest;
import org.soroth.procuctapi.features.order.dto.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(CreateOrderRequest request);
    List<OrderResponse> getAllOrders();
    List<OrderResponse>getAllOrderByCustomer(Integer customerId);

}
