package com.fashionstore.dao;

import com.fashionstore.model.ProductVariant;

import java.util.List;

public interface ProductVariantDAO {

    boolean saveVariant(ProductVariant variant);

    ProductVariant getVariantById(long variantId);

    List<ProductVariant> getVariantsByProductId(long productId);

    List<ProductVariant> getAvailableVariantsByProductId(long productId);

    boolean updateVariant(ProductVariant variant);

    boolean updateStock(long variantId, int stock);

    boolean increaseStock(long variantId, int quantity);

    boolean decreaseStock(long variantId, int quantity);

    boolean deleteVariant(long variantId);

    boolean isVariantAvailable(long variantId, int quantity);
}