package com.fashionstore.dao.impl;

import com.fashionstore.dao.OrderDAO;
import com.fashionstore.model.Order;
import com.fashionstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public boolean createOrder(Order order) {

        String sql =
                "INSERT INTO orders " +
                "(user_id, total_amount, payment_method, " +
                "order_status, shipping_address) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            setOrderParameters(ps, order);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public long createOrderAndReturnId(Order order) {

        String sql =
                "INSERT INTO orders " +
                "(user_id, total_amount, payment_method, " +
                "order_status, shipping_address) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS
                     )) {

            setOrderParameters(ps, order);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                return -1;
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getLong(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    @Override
    public Order getOrderById(long orderId) {

        String sql =
                "SELECT * FROM orders WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapOrder(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Order> getOrdersByUserId(long userId) {

        String sql =
                "SELECT * FROM orders " +
                "WHERE user_id = ? " +
                "ORDER BY order_date DESC";

        return getOrdersByLongParameter(sql, userId);
    }

    @Override
    public List<Order> getAllOrders() {

        String sql =
                "SELECT * FROM orders " +
                "ORDER BY order_date DESC";

        List<Order> orders = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                orders.add(mapOrder(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    @Override
    public List<Order> getOrdersByStatus(String orderStatus) {

        String sql =
                "SELECT * FROM orders " +
                "WHERE order_status = ? " +
                "ORDER BY order_date DESC";

        List<Order> orders = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, orderStatus);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    @Override
    public boolean updateOrderStatus(
            long orderId,
            String orderStatus) {

        String sql =
                "UPDATE orders SET order_status = ? " +
                "WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, orderStatus);
            ps.setLong(2, orderId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateOrder(Order order) {

        String sql =
                "UPDATE orders SET " +
                "user_id = ?, " +
                "total_amount = ?, " +
                "payment_method = ?, " +
                "order_status = ?, " +
                "shipping_address = ? " +
                "WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, order.getUserId());
            ps.setBigDecimal(2, order.getTotalAmount());
            ps.setString(3, order.getPaymentMethod());
            ps.setString(4, order.getOrderStatus());
            ps.setString(5, order.getShippingAddress());
            ps.setLong(6, order.getOrderId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteOrder(long orderId) {

        String sql =
                "DELETE FROM orders WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, orderId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void setOrderParameters(
            PreparedStatement ps,
            Order order) throws SQLException {

        ps.setLong(1, order.getUserId());
        ps.setBigDecimal(2, order.getTotalAmount());
        ps.setString(3, order.getPaymentMethod());
        ps.setString(4, order.getOrderStatus());
        ps.setString(5, order.getShippingAddress());
    }

    private List<Order> getOrdersByLongParameter(
            String sql,
            long value) {

        List<Order> orders = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, value);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    private Order mapOrder(ResultSet rs)
            throws SQLException {

        Order order = new Order();

        order.setOrderId(
                rs.getLong("order_id")
        );

        order.setUserId(
                rs.getLong("user_id")
        );

        order.setTotalAmount(
                rs.getBigDecimal("total_amount")
        );

        order.setPaymentMethod(
                rs.getString("payment_method")
        );

        order.setOrderStatus(
                rs.getString("order_status")
        );

        order.setShippingAddress(
                rs.getString("shipping_address")
        );

        Timestamp timestamp =
                rs.getTimestamp("order_date");

        if (timestamp != null) {
            order.setOrderDate(
                    timestamp.toLocalDateTime()
            );
        }

        return order;
    }
}