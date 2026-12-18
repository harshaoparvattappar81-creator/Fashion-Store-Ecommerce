package com.fashionstore.dao.impl;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {

    @Override
    public boolean saveProduct(Product product) {

        String sql = "INSERT INTO products " +
                     "(category_id, product_name, description, price, image_url) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, product.getCategoryId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getDescription());
            ps.setBigDecimal(4, product.getPrice());
            ps.setString(5, product.getImageUrl());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Product getProductById(long productId) {

        String sql = "SELECT * FROM products WHERE product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapProduct(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Product> getAllProducts() {

        String sql = "SELECT * FROM products " +
                     "ORDER BY product_id DESC";

        return executeProductListQuery(sql);
    }

    @Override
    public boolean updateProduct(Product product) {

        String sql = "UPDATE products SET " +
                     "category_id = ?, " +
                     "product_name = ?, " +
                     "description = ?, " +
                     "price = ?, " +
                     "image_url = ? " +
                     "WHERE product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, product.getCategoryId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getDescription());
            ps.setBigDecimal(4, product.getPrice());
            ps.setString(5, product.getImageUrl());
            ps.setLong(6, product.getProductId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteProduct(long productId) {

        String sql = "DELETE FROM products WHERE product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, productId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Product> getProductsByCategory(int categoryId) {

        String sql = "SELECT * FROM products " +
                     "WHERE category_id = ? " +
                     "ORDER BY product_id DESC";

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    @Override
    public List<Product> searchProducts(String searchTerm) {

        String sql = "SELECT * FROM products " +
                     "WHERE product_name LIKE ? " +
                     "OR description LIKE ? " +
                     "ORDER BY product_id DESC";

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            String pattern = "%" + searchTerm.trim() + "%";

            ps.setString(1, pattern);
            ps.setString(2, pattern);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    @Override
    public List<Product> getProductsBySize(String size) {

        String sql = "SELECT DISTINCT p.* " +
                     "FROM products p " +
                     "JOIN product_variants pv " +
                     "ON p.product_id = pv.product_id " +
                     "WHERE pv.size = ? " +
                     "AND pv.stock > 0 " +
                     "ORDER BY p.product_id DESC";

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, size);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    @Override
    public List<Product> getProductsByPriceRange(
            BigDecimal minPrice,
            BigDecimal maxPrice) {

        String sql = "SELECT * FROM products " +
                     "WHERE price BETWEEN ? AND ? " +
                     "ORDER BY price ASC";

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setBigDecimal(1, minPrice);
            ps.setBigDecimal(2, maxPrice);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    @Override
    public List<Product> getFilteredProducts(
            Integer categoryId,
            String searchTerm,
            String size,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String sortBy) {

        StringBuilder sql = new StringBuilder();

        sql.append("SELECT DISTINCT p.* ");
        sql.append("FROM products p ");

        if (size != null && !size.isBlank()) {
            sql.append("JOIN product_variants pv ");
            sql.append("ON p.product_id = pv.product_id ");
        }

        sql.append("WHERE 1 = 1 ");

        List<Object> parameters = new ArrayList<>();

        if (categoryId != null) {

            sql.append("AND p.category_id = ? ");
            parameters.add(categoryId);
        }

        if (searchTerm != null && !searchTerm.isBlank()) {

            sql.append(
                "AND (p.product_name LIKE ? " +
                "OR p.description LIKE ?) "
            );

            String pattern = "%" + searchTerm.trim() + "%";

            parameters.add(pattern);
            parameters.add(pattern);
        }

        if (size != null && !size.isBlank()) {

            sql.append("AND pv.size = ? ");
            sql.append("AND pv.stock > 0 ");

            parameters.add(size);
        }

        if (minPrice != null) {

            sql.append("AND p.price >= ? ");
            parameters.add(minPrice);
        }

        if (maxPrice != null) {

            sql.append("AND p.price <= ? ");
            parameters.add(maxPrice);
        }

        if ("priceAsc".equalsIgnoreCase(sortBy)) {

            sql.append("ORDER BY p.price ASC");

        } else if ("priceDesc".equalsIgnoreCase(sortBy)) {

            sql.append("ORDER BY p.price DESC");

        } else if ("newest".equalsIgnoreCase(sortBy)) {

            sql.append("ORDER BY p.created_at DESC");

        } else {

            sql.append("ORDER BY p.product_id DESC");
        }

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql.toString())) {

            for (int i = 0; i < parameters.size(); i++) {

                Object parameter = parameters.get(i);

                if (parameter instanceof Integer) {
                    ps.setInt(i + 1, (Integer) parameter);
                } else if (parameter instanceof BigDecimal) {
                    ps.setBigDecimal(i + 1, (BigDecimal) parameter);
                } else {
                    ps.setObject(i + 1, parameter);
                }
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    @Override
    public List<Product> getProductsSortedByPriceAscending() {

        return executeProductListQuery(
                "SELECT * FROM products ORDER BY price ASC"
        );
    }

    @Override
    public List<Product> getProductsSortedByPriceDescending() {

        return executeProductListQuery(
                "SELECT * FROM products ORDER BY price DESC"
        );
    }

    @Override
    public List<Product> getNewestProducts() {

        return executeProductListQuery(
                "SELECT * FROM products ORDER BY created_at DESC"
        );
    }

    private List<Product> executeProductListQuery(String sql) {

        List<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    private Product mapProduct(ResultSet rs) throws SQLException {

        Product product = new Product();

        product.setProductId(rs.getLong("product_id"));
        product.setCategoryId(rs.getInt("category_id"));
        product.setProductName(rs.getString("product_name"));
        product.setDescription(rs.getString("description"));
        product.setPrice(rs.getBigDecimal("price"));
        product.setImageUrl(rs.getString("image_url"));

        Timestamp timestamp = rs.getTimestamp("created_at");

        if (timestamp != null) {
            product.setCreatedAt(timestamp.toLocalDateTime());
        }

        return product;
    }
}