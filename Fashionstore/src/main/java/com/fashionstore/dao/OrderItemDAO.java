package com.fashionstore.dao;

import com.fashionstore.model.OrderItem;

import java.util.List;

public interface OrderItemDAO {

    boolean addOrderItem(OrderItem orderItem);

    boolean addOrderItems(List<OrderItem> orderItems);

    OrderItem getOrderItemById(long orderItemId);

    List<OrderItem> getOrderItemsByOrderId(long orderId);

    boolean updateOrderItem(OrderItem orderItem);

    boolean deleteOrderItem(long orderItemId);

    boolean deleteOrderItemsByOrderId(long orderId);
}