package com.fashionstore.dao.impl;

import com.fashionstore.dao.CheckoutDAO;
import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class CheckoutDAOImpl implements CheckoutDAO {

    @Override
    public long placeOrder(
            Order order,
            List<OrderItem> orderItems) {

        String orderSql =
                "INSERT INTO orders " +
                "(user_id, total_amount, payment_method, " +
                "order_status, shipping_address) " +
                "VALUES (?, ?, ?, ?, ?)";

        String itemSql =
                "INSERT INTO order_items " +
                "(order_id, variant_id, product_name, size, " +
                "quantity, unit_price, subtotal) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        String stockSql =
                "UPDATE product_variants " +
                "SET stock = stock - ? " +
                "WHERE variant_id = ? AND stock >= ?";

        Connection connection = null;

        try {

            connection = DBConnection.getConnection();

            connection.setAutoCommit(false);

            long orderId;

            // Create order
            try (PreparedStatement orderStatement =
                         connection.prepareStatement(
                                 orderSql,
                                 Statement.RETURN_GENERATED_KEYS
                         )) {

                orderStatement.setLong(
                        1,
                        order.getUserId()
                );

                orderStatement.setBigDecimal(
                        2,
                        order.getTotalAmount()
                );

                orderStatement.setString(
                        3,
                        order.getPaymentMethod()
                );

                orderStatement.setString(
                        4,
                        order.getOrderStatus()
                );

                orderStatement.setString(
                        5,
                        order.getShippingAddress()
                );

                int rows =
                        orderStatement.executeUpdate();

                if (rows == 0) {
                    connection.rollback();
                    return -1;
                }

                try (ResultSet keys =
                             orderStatement.getGeneratedKeys()) {

                    if (!keys.next()) {
                        connection.rollback();
                        return -1;
                    }

                    orderId = keys.getLong(1);
                }
            }


            // Insert order items
            try (PreparedStatement itemStatement =
                         connection.prepareStatement(itemSql)) {

                for (OrderItem item : orderItems) {

                    itemStatement.setLong(
                            1,
                            orderId
                    );

                    itemStatement.setLong(
                            2,
                            item.getVariantId()
                    );

                    itemStatement.setString(
                            3,
                            item.getProductName()
                    );

                    itemStatement.setString(
                            4,
                            item.getSize()
                    );

                    itemStatement.setInt(
                            5,
                            item.getQuantity()
                    );

                    itemStatement.setBigDecimal(
                            6,
                            item.getUnitPrice()
                    );

                    itemStatement.setBigDecimal(
                            7,
                            item.getSubtotal()
                    );

                    itemStatement.addBatch();
                }

                itemStatement.executeBatch();
            }


            // Reduce stock
            try (PreparedStatement stockStatement =
                         connection.prepareStatement(stockSql)) {

                for (OrderItem item : orderItems) {

                    stockStatement.setInt(
                            1,
                            item.getQuantity()
                    );

                    stockStatement.setLong(
                            2,
                            item.getVariantId()
                    );

                    stockStatement.setInt(
                            3,
                            item.getQuantity()
                    );

                    int rows =
                            stockStatement.executeUpdate();

                    if (rows == 0) {
                        connection.rollback();
                        return -1;
                    }
                }
            }


            connection.commit();

            return orderId;

        } catch (SQLException e) {

            e.printStackTrace();

            if (connection != null) {

                try {
                    connection.rollback();
                } catch (SQLException rollbackException) {
                    rollbackException.printStackTrace();
                }
            }

            return -1;

        } finally {

            if (connection != null) {

                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}