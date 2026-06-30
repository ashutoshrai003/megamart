package com.megamart.service.Impl;

import com.megamart.dto.OrderDTO;
import com.megamart.entity.*;
import com.megamart.exception.OrderNotFoundException;
import com.megamart.exception.UserNotFoundException;
import com.megamart.repository.CartRepository;
import com.megamart.repository.OrderRepository;
import com.megamart.repository.UserRepository;
import com.megamart.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl
        implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;

    @Override
    public OrderDTO createOrder(Long userId,
                                String shippingAddress,
                                String paymentMethod) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found!"));

        Cart cart = cartRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cart is empty!"));

        if (cart.getCartItems().isEmpty()) {
            throw new RuntimeException(
                    "Cart is empty!");
        }

        Order order = new Order();
        order.setUser(user);
        order.setShippingAddress(shippingAddress);
        order.setPaymentMethod(paymentMethod);
        order.setOrderStatus(OrderStatus.PENDING);
        order.setTotalAmount(cart.getTotalPrice());

        List<OrderItem> orderItems =
                cart.getCartItems().stream()
                        .map(cartItem -> {
                            OrderItem orderItem =
                                    new OrderItem();
                            orderItem.setOrder(order);
                            orderItem.setProduct(
                                    cartItem.getProduct());
                            orderItem.setQuantity(
                                    cartItem.getQuantity());
                            orderItem.setPrice(
                                    cartItem.getPrice());
                            return orderItem;
                        })
                        .collect(Collectors.toList());

        order.setOrderItems(orderItems);
        Order saved = orderRepository.save(order);

        cart.getCartItems().clear();
        cart.setTotalPrice(0.0);
        cartRepository.save(cart);

        return mapToDTO(saved);
    }

    @Override
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository
                .findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found with id: "
                                        + id));
        return mapToDTO(order);
    }

    @Override
    public List<OrderDTO> getOrdersByUserId(
            Long userId) {
        return orderRepository
                .findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDTO updateOrderStatus(Long id,
                                      OrderStatus status) {
        Order order = orderRepository
                .findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found with id: "
                                        + id));
        order.setOrderStatus(status);
        return mapToDTO(orderRepository.save(order));
    }

    @Override
    public void cancelOrder(Long id) {
        Order order = orderRepository
                .findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found with id: "
                                        + id));
        order.setOrderStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    private OrderDTO mapToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setUserId(order.getUser().getId());
        dto.setOrderStatus(order.getOrderStatus());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setShippingAddress(
                order.getShippingAddress());
        dto.setPaymentMethod(
                order.getPaymentMethod());
        dto.setPaid(order.isPaid());
        dto.setOrderDate(order.getOrderDate());

        List<OrderDTO.OrderItemDTO> itemDTOs =
                order.getOrderItems().stream()
                        .map(item -> {
                            OrderDTO.OrderItemDTO itemDTO =
                                    new OrderDTO.OrderItemDTO();
                            itemDTO.setId(item.getId());
                            itemDTO.setProductId(
                                    item.getProduct().getId());
                            itemDTO.setProductName(
                                    item.getProduct().getName());
                            itemDTO.setPrice(item.getPrice());
                            itemDTO.setQuantity(
                                    item.getQuantity());
                            return itemDTO;
                        })
                        .collect(Collectors.toList());

        dto.setOrderItems(itemDTOs);
        return dto;
    }
}
