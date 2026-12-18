package com.fashionstore.dao.impl;

import com.fashionstore.dao.CartItemDAO;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.CartItemDetails;
import com.fashionstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartItemDAOImpl implements CartItemDAO {

    @Override
    public boolean addCartItem(CartItem cartItem) {

        String sql =
                "INSERT INTO cart_items " +
                "(cart_id, variant_id, quantity) " +
                "VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE " +
                "quantity = quantity + VALUES(quantity)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartItem.getCartId());
            ps.setLong(2, cartItem.getVariantId());
            ps.setInt(3, cartItem.getQuantity());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public CartItem getCartItemById(long cartItemId) {

        String sql =
                "SELECT * FROM cart_items " +
                "WHERE cart_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartItemId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCartItem(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    @Override
    public CartItem getCartItem(
            long cartId,
            long variantId) {

        String sql =
                "SELECT * FROM cart_items " +
                "WHERE cart_id = ? " +
                "AND variant_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartId);
            ps.setLong(2, variantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCartItem(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    @Override
    public List<CartItem> getCartItemsByCartId(
            long cartId) {

        String sql =
                "SELECT * FROM cart_items " +
                "WHERE cart_id = ? " +
                "ORDER BY cart_item_id";

        List<CartItem> items = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    items.add(mapCartItem(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }


    @Override
    public List<CartItemDetails> getCartItemsWithDetails(
            long cartId) {

        String sql =
                "SELECT " +
                "ci.cart_item_id, " +
                "ci.cart_id, " +
                "ci.variant_id, " +
                "ci.quantity, " +
                "pv.product_id, " +
                "pv.size, " +
                "pv.stock, " +
                "p.product_name, " +
                "p.image_url, " +
                "p.price " +
                "FROM cart_items ci " +
                "JOIN product_variants pv " +
                "ON ci.variant_id = pv.variant_id " +
                "JOIN products p " +
                "ON pv.product_id = p.product_id " +
                "WHERE ci.cart_id = ? " +
                "ORDER BY ci.cart_item_id";

        List<CartItemDetails> items =
                new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    CartItemDetails item =
                            new CartItemDetails();

                    item.setCartItemId(
                            rs.getLong("cart_item_id")
                    );

                    item.setCartId(
                            rs.getLong("cart_id")
                    );

                    item.setVariantId(
                            rs.getLong("variant_id")
                    );

                    item.setQuantity(
                            rs.getInt("quantity")
                    );

                    item.setProductId(
                            rs.getLong("product_id")
                    );

                    item.setProductName(
                            rs.getString("product_name")
                    );

                    item.setImageUrl(
                            rs.getString("image_url")
                    );

                    item.setSize(
                            rs.getString("size")
                    );

                    item.setPrice(
                            rs.getBigDecimal("price")
                    );

                    item.setStock(
                            rs.getInt("stock")
                    );

                    items.add(item);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }


    @Override
    public boolean updateQuantity(
            long cartItemId,
            int quantity) {

        String sql =
                "UPDATE cart_items " +
                "SET quantity = ? " +
                "WHERE cart_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setLong(2, cartItemId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public boolean increaseQuantity(
            long cartItemId,
            int quantity) {

        String sql =
                "UPDATE cart_items " +
                "SET quantity = quantity + ? " +
                "WHERE cart_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setLong(2, cartItemId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public boolean decreaseQuantity(
            long cartItemId,
            int quantity) {

        String sql =
                "UPDATE cart_items " +
                "SET quantity = quantity - ? " +
                "WHERE cart_item_id = ? " +
                "AND quantity > ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setLong(2, cartItemId);
            ps.setInt(3, quantity);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public boolean removeCartItem(
            long cartItemId) {

        String sql =
                "DELETE FROM cart_items " +
                "WHERE cart_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartItemId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public boolean removeCartItemByVariant(
            long cartId,
            long variantId) {

        String sql =
                "DELETE FROM cart_items " +
                "WHERE cart_id = ? " +
                "AND variant_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartId);
            ps.setLong(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public boolean clearCartItems(long cartId) {

        String sql =
                "DELETE FROM cart_items " +
                "WHERE cart_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartId);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public boolean isVariantInCart(
            long cartId,
            long variantId) {

        String sql =
                "SELECT 1 FROM cart_items " +
                "WHERE cart_id = ? " +
                "AND variant_id = ? " +
                "LIMIT 1";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, cartId);
            ps.setLong(2, variantId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    private CartItem mapCartItem(
            ResultSet rs) throws SQLException {

        CartItem item = new CartItem();

        item.setCartItemId(
                rs.getLong("cart_item_id")
        );

        item.setCartId(
                rs.getLong("cart_id")
        );

        item.setVariantId(
                rs.getLong("variant_id")
        );

        item.setQuantity(
                rs.getInt("quantity")
        );

        return item;
    }
}