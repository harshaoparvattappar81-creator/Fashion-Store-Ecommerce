package com.fashionstore.dao;

import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;

import java.util.List;

public interface CheckoutDAO {

    long placeOrder(
            Order order,
            List<OrderItem> orderItems
    );
}