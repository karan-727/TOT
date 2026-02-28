package com.tasteoftradition.order;

import java.util.List;

public interface OrderService {
    Order placeOrder(OrderRequest orderRequest, String username);
    List<Order> getMyOrders(String username);
    List<Order> getSellerOrders(String username);
    Order updateOrderStatus(Long orderId, String status, String username);
}
