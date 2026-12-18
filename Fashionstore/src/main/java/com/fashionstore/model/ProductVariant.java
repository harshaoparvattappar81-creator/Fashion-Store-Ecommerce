package com.fashionstore.model;

public class ProductVariant {

    private long variantId;
    private long productId;
    private String size;
    private int stock;

    public ProductVariant() {
    }

    public ProductVariant(long variantId, long productId, String size, int stock) {
        this.variantId = variantId;
        this.productId = productId;
        this.size = size;
        this.stock = stock;
    }

    public long getVariantId() {
        return variantId;
    }

    public void setVariantId(long variantId) {
        this.variantId = variantId;
    }

    public long getProductId() {
        return productId;
    }

    public void setProductId(long productId) {
        this.productId = productId;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}