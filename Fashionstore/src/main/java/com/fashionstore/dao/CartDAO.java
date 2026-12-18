package com.fashionstore.dao;

import com.fashionstore.model.Cart;

public interface CartDAO {

    boolean createCart(Cart cart);

    Cart getCartById(long cartId);

    Cart getCartByUserId(long userId);

    boolean updateCart(Cart cart);

    boolean deleteCart(long cartId);

    boolean clearCart(long cartId);

    boolean cartExistsForUser(long userId);
}