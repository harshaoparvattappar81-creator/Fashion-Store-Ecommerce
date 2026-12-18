package com.fashionstore.controller;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.CartItemDAO;
import com.fashionstore.dao.ProductVariantDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.CartItemDAOImpl;
import com.fashionstore.dao.impl.ProductVariantDAOImpl;
import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.CartItemDetails;
import com.fashionstore.model.ProductVariant;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;
    private CartItemDAO cartItemDAO;
    private ProductVariantDAO variantDAO;


    @Override
    public void init() {

        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
        variantDAO = new ProductVariantDAOImpl();
    }


    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        User user =
                getLoggedInUser(request);

        if (user == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/login"
            );

            return;
        }

        Cart cart =
                getOrCreateCart(
                        user.getUserId()
                );

        List<CartItemDetails> cartItems =
                cartItemDAO.getCartItemsWithDetails(
                        cart.getCartId()
                );

        BigDecimal cartTotal =
                calculateTotal(cartItems);

        request.setAttribute(
                "cart",
                cart
        );

        request.setAttribute(
                "cartItems",
                cartItems
        );

        request.setAttribute(
                "cartTotal",
                cartTotal
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/cart.jsp"
        ).forward(
                request,
                response
        );
    }


    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        User user =
                getLoggedInUser(request);

        if (user == null) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/login"
            );

            return;
        }

        Cart cart =
                getOrCreateCart(
                        user.getUserId()
                );

        String action =
                request.getParameter("action");


        try {

            if ("add".equals(action)) {

                addToCart(
                        request,
                        cart
                );

            } else if ("update".equals(action)) {

                updateCartItem(
                        request,
                        cart
                );

            } else if ("remove".equals(action)) {

                removeCartItem(request);

            } else if ("clear".equals(action)) {

                cartItemDAO.clearCartItems(
                        cart.getCartId()
                );
            }

        } catch (NumberFormatException e) {

            e.printStackTrace();
        }


        response.sendRedirect(
                request.getContextPath()
                + "/cart"
        );
    }


    private void addToCart(
            HttpServletRequest request,
            Cart cart) {

        long variantId =
                Long.parseLong(
                        request.getParameter(
                                "variantId"
                        )
                );

        int quantity =
                Integer.parseInt(
                        request.getParameter(
                                "quantity"
                        )
                );

        if (quantity <= 0) {
            return;
        }


        ProductVariant variant =
                variantDAO.getVariantById(
                        variantId
                );

        if (variant == null) {
            return;
        }


        CartItem existingItem =
                cartItemDAO.getCartItem(
                        cart.getCartId(),
                        variantId
                );


        int finalQuantity = quantity;

        if (existingItem != null) {

            finalQuantity =
                    existingItem.getQuantity()
                    + quantity;
        }


        if (finalQuantity > variant.getStock()) {
            return;
        }


        if (existingItem != null) {

            cartItemDAO.updateQuantity(
                    existingItem.getCartItemId(),
                    finalQuantity
            );

        } else {

            CartItem cartItem =
                    new CartItem();

            cartItem.setCartId(
                    cart.getCartId()
            );

            cartItem.setVariantId(
                    variantId
            );

            cartItem.setQuantity(
                    quantity
            );

            cartItemDAO.addCartItem(
                    cartItem
            );
        }
    }


    private void updateCartItem(
            HttpServletRequest request,
            Cart cart) {

        long cartItemId =
                Long.parseLong(
                        request.getParameter(
                                "cartItemId"
                        )
                );

        int quantity =
                Integer.parseInt(
                        request.getParameter(
                                "quantity"
                        )
                );

        if (quantity <= 0) {
            return;
        }


        List<CartItemDetails> items =
                cartItemDAO.getCartItemsWithDetails(
                        cart.getCartId()
                );


        for (CartItemDetails item : items) {

            if (item.getCartItemId()
                    == cartItemId) {

                if (quantity <= item.getStock()) {

                    cartItemDAO.updateQuantity(
                            cartItemId,
                            quantity
                    );
                }

                break;
            }
        }
    }


    private void removeCartItem(
            HttpServletRequest request) {

        long cartItemId =
                Long.parseLong(
                        request.getParameter(
                                "cartItemId"
                        )
                );

        cartItemDAO.removeCartItem(
                cartItemId
        );
    }


    private BigDecimal calculateTotal(
            List<CartItemDetails> items) {

        BigDecimal total =
                BigDecimal.ZERO;

        for (CartItemDetails item : items) {

            total = total.add(
                    item.getSubtotal()
            );
        }

        return total;
    }


    private Cart getOrCreateCart(
            long userId) {

        Cart cart =
                cartDAO.getCartByUserId(
                        userId
                );

        if (cart == null) {

            Cart newCart =
                    new Cart();

            newCart.setUserId(
                    userId
            );

            cartDAO.createCart(
                    newCart
            );

            cart =
                    cartDAO.getCartByUserId(
                            userId
                    );
        }

        return cart;
    }


    private User getLoggedInUser(
            HttpServletRequest request) {

        HttpSession session =
                request.getSession(false);

        if (session == null) {
            return null;
        }

        return (User) session.getAttribute(
                "loggedInUser"
        );
    }
}