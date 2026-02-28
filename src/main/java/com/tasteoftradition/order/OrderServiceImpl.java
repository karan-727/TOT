package com.tasteoftradition.order;

import com.tasteoftradition.entity.*;
import com.tasteoftradition.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SellerRepository sellerRepository;

    @Override
    @Transactional
    public Order placeOrder(OrderRequest orderRequest, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Error: User not found."));

        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Error: Cart not found."));

        if (cart.getCartItems().isEmpty()) {
            throw new RuntimeException("Error: Cart is empty!");
        }

        Order order = new Order();
        order.setBuyer(user);
        order.setTotalAmount(cart.getTotalAmount());
        order.setStatus(Order.OrderStatus.PENDING);
        order.setPaymentId("PAY-" + System.currentTimeMillis());

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getCartItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setFood(cartItem.getFood());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getFood().getPrice());
            orderItems.add(orderItem);
        }

        order.setOrderItems(orderItems);
        Order savedOrder = orderRepository.save(order);

        cart.getCartItems().clear();
        cart.setTotalAmount(0.0);
        cartRepository.save(cart);

        return savedOrder;
    }

    @Override
    public List<Order> getMyOrders(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Error: User not found."));
        return orderRepository.findByBuyerId(user.getId());
    }

    @Override
    public List<Order> getSellerOrders(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Error: User not found."));
        Seller seller = sellerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Error: Seller not found."));

        List<Order> allOrders = orderRepository.findAll();
        return allOrders.stream()
                .filter(order -> order.getOrderItems().stream()
                        .anyMatch(item -> item.getFood().getSeller().getId().equals(seller.getId())))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Order updateOrderStatus(Long orderId, String status, String username) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Error: Order not found."));
        
        try {
            Order.OrderStatus newStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            order.setStatus(newStatus);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Error: Invalid order status.");
        }

        return orderRepository.save(order);
    }
}
