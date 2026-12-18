package com.fashionstore.dao;

import com.fashionstore.model.CartItem;
import com.fashionstore.model.CartItemDetails;

import java.util.List;

public interface CartItemDAO {

    boolean addCartItem(CartItem cartItem);

    CartItem getCartItemById(long cartItemId);

    CartItem getCartItem(long cartId, long variantId);

    List<CartItem> getCartItemsByCartId(long cartId);

    List<CartItemDetails> getCartItemsWithDetails(long cartId);

    boolean updateQuantity(long cartItemId, int quantity);

    boolean increaseQuantity(long cartItemId, int quantity);

    boolean decreaseQuantity(long cartItemId, int quantity);

    boolean removeCartItem(long cartItemId);

    boolean removeCartItemByVariant(
            long cartId,
            long variantId
    );

    boolean clearCartItems(long cartId);

    boolean isVariantInCart(
            long cartId,
            long variantId
    );
}