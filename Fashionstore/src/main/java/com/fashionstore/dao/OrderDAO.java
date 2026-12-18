package com.fashionstore.dao;

import com.fashionstore.model.Order;

import java.util.List;

public interface OrderDAO {

    boolean createOrder(Order order);

    long createOrderAndReturnId(Order order);

    Order getOrderById(long orderId);

    List<Order> getOrdersByUserId(long userId);

    List<Order> getAllOrders();

    List<Order> getOrdersByStatus(String orderStatus);

    boolean updateOrderStatus(
            long orderId,
            String orderStatus
    );

    boolean updateOrder(Order order);

    boolean deleteOrder(long orderId);
}