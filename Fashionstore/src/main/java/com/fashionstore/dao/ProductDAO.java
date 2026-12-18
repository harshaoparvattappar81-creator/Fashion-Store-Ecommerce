package com.fashionstore.dao;

import com.fashionstore.model.Product;

import java.math.BigDecimal;
import java.util.List;

public interface ProductDAO {

    boolean saveProduct(Product product);

    Product getProductById(long productId);

    List<Product> getAllProducts();

    boolean updateProduct(Product product);

    boolean deleteProduct(long productId);

    List<Product> getProductsByCategory(int categoryId);

    List<Product> searchProducts(String searchTerm);

    List<Product> getProductsBySize(String size);

    List<Product> getProductsByPriceRange(
            BigDecimal minPrice,
            BigDecimal maxPrice
    );

    List<Product> getFilteredProducts(
            Integer categoryId,
            String searchTerm,
            String size,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String sortBy
    );

    List<Product> getProductsSortedByPriceAscending();

    List<Product> getProductsSortedByPriceDescending();

    List<Product> getNewestProducts();
}