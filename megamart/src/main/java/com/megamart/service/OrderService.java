package com.megamart.service;

import com.megamart.dto.OrderDTO;
import com.megamart.entity.OrderStatus;
import java.util.List;

public interface OrderService {

    OrderDTO createOrder(Long userId,
                         String shippingAddress,
                         String paymentMethod);

    OrderDTO getOrderById(Long id);

    List<OrderDTO> getOrdersByUserId(Long userId);

    List<OrderDTO> getAllOrders();

    OrderDTO updateOrderStatus(Long id,
                               OrderStatus status);

    void cancelOrder(Long id);
}
