package com.fashionstore.dao.impl;

import com.fashionstore.dao.ProductVariantDAO;
import com.fashionstore.model.ProductVariant;
import com.fashionstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    @Override
    public boolean saveVariant(ProductVariant variant) {

        String sql = "INSERT INTO product_variants " +
                     "(product_id, size, stock) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setInt(3, variant.getStock());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ProductVariant getVariantById(long variantId) {

        String sql =
                "SELECT * FROM product_variants WHERE variant_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, variantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapVariant(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<ProductVariant> getVariantsByProductId(long productId) {

        String sql =
                "SELECT * FROM product_variants " +
                "WHERE product_id = ? ORDER BY size";

        return getVariants(sql, productId);
    }

    @Override
    public List<ProductVariant> getAvailableVariantsByProductId(
            long productId) {

        String sql =
                "SELECT * FROM product_variants " +
                "WHERE product_id = ? AND stock > 0 " +
                "ORDER BY size";

        return getVariants(sql, productId);
    }

    @Override
    public boolean updateVariant(ProductVariant variant) {

        String sql =
                "UPDATE product_variants SET " +
                "product_id = ?, size = ?, stock = ? " +
                "WHERE variant_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setInt(3, variant.getStock());
            ps.setLong(4, variant.getVariantId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateStock(long variantId, int stock) {

        String sql =
                "UPDATE product_variants SET stock = ? " +
                "WHERE variant_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, stock);
            ps.setLong(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean increaseStock(long variantId, int quantity) {

        String sql =
                "UPDATE product_variants " +
                "SET stock = stock + ? " +
                "WHERE variant_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setLong(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean decreaseStock(long variantId, int quantity) {

        String sql =
                "UPDATE product_variants " +
                "SET stock = stock - ? " +
                "WHERE variant_id = ? AND stock >= ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setLong(2, variantId);
            ps.setInt(3, quantity);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteVariant(long variantId) {

        String sql =
                "DELETE FROM product_variants WHERE variant_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, variantId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean isVariantAvailable(long variantId, int quantity) {

        String sql =
                "SELECT stock FROM product_variants " +
                "WHERE variant_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, variantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("stock") >= quantity;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    private List<ProductVariant> getVariants(
            String sql,
            long productId) {

        List<ProductVariant> variants = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    variants.add(mapVariant(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return variants;
    }

    private ProductVariant mapVariant(ResultSet rs)
            throws SQLException {

        ProductVariant variant = new ProductVariant();

        variant.setVariantId(rs.getLong("variant_id"));
        variant.setProductId(rs.getLong("product_id"));
        variant.setSize(rs.getString("size"));
        variant.setStock(rs.getInt("stock"));

        return variant;
    }
}