package com.fashionstore.dao.impl;

import com.fashionstore.dao.OrderItemDAO;
import com.fashionstore.model.OrderItem;
import com.fashionstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDAOImpl implements OrderItemDAO {

    @Override
    public boolean addOrderItem(OrderItem orderItem) {

        String sql =
                "INSERT INTO order_items " +
                "(order_id, variant_id, product_name, size, " +
                "quantity, unit_price, subtotal) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            setOrderItemParameters(ps, orderItem);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean addOrderItems(
            List<OrderItem> orderItems) {

        if (orderItems == null || orderItems.isEmpty()) {
            return false;
        }

        String sql =
                "INSERT INTO order_items " +
                "(order_id, variant_id, product_name, size, " +
                "quantity, unit_price, subtotal) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            for (OrderItem orderItem : orderItems) {

                setOrderItemParameters(ps, orderItem);

                ps.addBatch();
            }

            int[] results = ps.executeBatch();

            for (int result : results) {

                if (result == 0) {
                    return false;
                }
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public OrderItem getOrderItemById(long orderItemId) {

        String sql =
                "SELECT * FROM order_items " +
                "WHERE order_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, orderItemId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapOrderItem(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<OrderItem> getOrderItemsByOrderId(
            long orderId) {

        String sql =
                "SELECT * FROM order_items " +
                "WHERE order_id = ? " +
                "ORDER BY order_item_id";

        List<OrderItem> items = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    items.add(mapOrderItem(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    @Override
    public boolean updateOrderItem(
            OrderItem orderItem) {

        String sql =
                "UPDATE order_items SET " +
                "variant_id = ?, " +
                "product_name = ?, " +
                "size = ?, " +
                "quantity = ?, " +
                "unit_price = ?, " +
                "subtotal = ? " +
                "WHERE order_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(
                    1,
                    orderItem.getVariantId()
            );

            ps.setString(
                    2,
                    orderItem.getProductName()
            );

            ps.setString(
                    3,
                    orderItem.getSize()
            );

            ps.setInt(
                    4,
                    orderItem.getQuantity()
            );

            ps.setBigDecimal(
                    5,
                    orderItem.getUnitPrice()
            );

            ps.setBigDecimal(
                    6,
                    orderItem.getSubtotal()
            );

            ps.setLong(
                    7,
                    orderItem.getOrderItemId()
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteOrderItem(long orderItemId) {

        String sql =
                "DELETE FROM order_items " +
                "WHERE order_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, orderItemId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteOrderItemsByOrderId(
            long orderId) {

        String sql =
                "DELETE FROM order_items " +
                "WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, orderId);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void setOrderItemParameters(
            PreparedStatement ps,
            OrderItem orderItem) throws SQLException {

        ps.setLong(
                1,
                orderItem.getOrderId()
        );

        ps.setLong(
                2,
                orderItem.getVariantId()
        );

        ps.setString(
                3,
                orderItem.getProductName()
        );

        ps.setString(
                4,
                orderItem.getSize()
        );

        ps.setInt(
                5,
                orderItem.getQuantity()
        );

        ps.setBigDecimal(
                6,
                orderItem.getUnitPrice()
        );

        ps.setBigDecimal(
                7,
                orderItem.getSubtotal()
        );
    }

    private OrderItem mapOrderItem(
            ResultSet rs) throws SQLException {

        OrderItem item = new OrderItem();

        item.setOrderItemId(
                rs.getLong("order_item_id")
        );

        item.setOrderId(
                rs.getLong("order_id")
        );

        item.setVariantId(
                rs.getLong("variant_id")
        );

        item.setProductName(
                rs.getString("product_name")
        );

        item.setSize(
                rs.getString("size")
        );

        item.setQuantity(
                rs.getInt("quantity")
        );

        item.setUnitPrice(
                rs.getBigDecimal("unit_price")
        );

        item.setSubtotal(
                rs.getBigDecimal("subtotal")
        );

        return item;
    }
}