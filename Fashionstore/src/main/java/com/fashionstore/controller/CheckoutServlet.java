package com.fashionstore.controller;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.CartItemDAO;
import com.fashionstore.dao.CheckoutDAO;
import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.CartItemDAOImpl;
import com.fashionstore.dao.impl.CheckoutDAOImpl;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.Cart;
import com.fashionstore.model.CartItemDetails;
import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;
    private CartItemDAO cartItemDAO;
    private CheckoutDAO checkoutDAO;
    private UserDAO userDAO;

    @Override
    public void init() {

        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
        checkoutDAO = new CheckoutDAOImpl();
        userDAO = new UserDAOImpl();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        User sessionUser = getLoggedInUser(request);

        if (sessionUser == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        User user =
                userDAO.getUserById(
                        sessionUser.getUserId()
                );

        Cart cart =
                cartDAO.getCartByUserId(
                        user.getUserId()
                );

        if (cart == null) {
            response.sendRedirect(
                    request.getContextPath() + "/cart"
            );
            return;
        }

        List<CartItemDetails> items =
                cartItemDAO.getCartItemsWithDetails(
                        cart.getCartId()
                );

        if (items.isEmpty()) {
            response.sendRedirect(
                    request.getContextPath() + "/cart"
            );
            return;
        }

        BigDecimal total = BigDecimal.ZERO;

        for (CartItemDetails item : items) {
            total = total.add(
                    item.getSubtotal()
            );
        }

        request.setAttribute("user", user);
        request.setAttribute("cartItems", items);
        request.setAttribute("cartTotal", total);

        request.getRequestDispatcher(
                "/WEB-INF/views/checkout.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        User user = getLoggedInUser(request);

        if (user == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        String paymentMethod =
                request.getParameter("paymentMethod");

        if (paymentMethod == null
                || paymentMethod.isBlank()) {

            request.setAttribute(
                    "error",
                    "Please select a payment method."
            );

            doGet(request, response);
            return;
        }

        Cart cart =
                cartDAO.getCartByUserId(
                        user.getUserId()
                );

        if (cart == null) {
            response.sendRedirect(
                    request.getContextPath() + "/cart"
            );
            return;
        }

        List<CartItemDetails> cartItems =
                cartItemDAO.getCartItemsWithDetails(
                        cart.getCartId()
                );

        if (cartItems.isEmpty()) {
            response.sendRedirect(
                    request.getContextPath() + "/cart"
            );
            return;
        }

        List<OrderItem> orderItems =
                new ArrayList<>();

        BigDecimal total = BigDecimal.ZERO;

        for (CartItemDetails cartItem : cartItems) {

            if (cartItem.getQuantity()
                    > cartItem.getStock()) {

                request.setAttribute(
                        "error",
                        "Some products do not have enough stock."
                );

                doGet(request, response);
                return;
            }

            OrderItem orderItem =
                    new OrderItem();

            orderItem.setVariantId(
                    cartItem.getVariantId()
            );

            orderItem.setProductName(
                    cartItem.getProductName()
            );

            orderItem.setSize(
                    cartItem.getSize()
            );

            orderItem.setQuantity(
                    cartItem.getQuantity()
            );

            orderItem.setUnitPrice(
                    cartItem.getPrice()
            );

            BigDecimal subtotal =
                    cartItem.getSubtotal();

            orderItem.setSubtotal(subtotal);

            total = total.add(subtotal);

            orderItems.add(orderItem);
        }

        Order order =
                new Order();

        order.setUserId(
                user.getUserId()
        );

        order.setTotalAmount(total);

        order.setPaymentMethod(
                paymentMethod
        );

        order.setOrderStatus(
                "PLACED"
        );

        order.setShippingAddress(
                user.getAddress()
        );

        long orderId =
                checkoutDAO.placeOrder(
                        order,
                        orderItems
                );

        if (orderId == -1) {

            request.setAttribute(
                    "error",
                    "Unable to place order. Please try again."
            );

            doGet(request, response);
            return;
        }

        cartItemDAO.clearCartItems(
                cart.getCartId()
        );

        response.sendRedirect(
                request.getContextPath()
                + "/order-confirmation?id="
                + orderId
        );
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