<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>
        Shopping Cart - Fashion Store
    </title>


    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/cart.css">

</head>


<body>


    <%@ include file="partials/navbar.jsp" %>


    <main class="cart-page">

        <div class="cart-container">


            <div class="cart-heading">

                <p>
                    SHOPPING BAG
                </p>

                <h1>
                    Your Cart
                </h1>

            </div>


            <c:choose>


                <c:when test="${not empty cartItems}">


                    <div class="cart-layout">


                        <section class="cart-items">


                            <c:forEach
                                    var="item"
                                    items="${cartItems}">


                                <div class="cart-item">


                                    <div class="cart-item-image">


                                        <c:choose>


                                            <c:when test="${not empty item.imageUrl}">

                                                <img
                                                    src="${pageContext.request.contextPath}/assets/${item.imageUrl}"
                                                    alt="${item.productName}">

                                            </c:when>


                                            <c:otherwise>

                                                <div class="cart-placeholder">
                                                    FASHION
                                                </div>

                                            </c:otherwise>


                                        </c:choose>


                                    </div>


                                    <div class="cart-item-details">


                                        <p class="item-category">
                                            FASHION
                                        </p>


                                        <h2>
                                            ${item.productName}
                                        </h2>


                                        <p class="cart-size">
                                            Size:
                                            <strong>
                                                ${item.size}
                                            </strong>
                                        </p>


                                        <p class="cart-price">
                                            ₹${item.price}
                                        </p>


                                        <p class="cart-stock">

                                            <c:choose>

                                                <c:when test="${item.stock > 0}">
                                                    In Stock
                                                </c:when>

                                                <c:otherwise>
                                                    Out of Stock
                                                </c:otherwise>

                                            </c:choose>

                                        </p>


                                        <form
                                            action="${pageContext.request.contextPath}/cart"
                                            method="post"
                                            class="cart-quantity-form">

                                            <input
                                                type="hidden"
                                                name="action"
                                                value="update">

                                            <input
                                                type="hidden"
                                                name="cartItemId"
                                                value="${item.cartItemId}">


                                            <label for="quantity-${item.cartItemId}">
                                                Quantity
                                            </label>


                                            <input
                                                id="quantity-${item.cartItemId}"
                                                type="number"
                                                name="quantity"
                                                value="${item.quantity}"
                                                min="1"
                                                max="${item.stock}"
                                                required>


                                            <button type="submit">
                                                Update
                                            </button>

                                        </form>


                                        <form
                                            action="${pageContext.request.contextPath}/cart"
                                            method="post">

                                            <input
                                                type="hidden"
                                                name="action"
                                                value="remove">

                                            <input
                                                type="hidden"
                                                name="cartItemId"
                                                value="${item.cartItemId}">


                                            <button
                                                type="submit"
                                                class="remove-cart-button">

                                                Remove

                                            </button>

                                        </form>


                                    </div>


                                    <div class="cart-item-subtotal">

                                        <span>
                                            Subtotal
                                        </span>

                                        <strong>
                                            ₹${item.subtotal}
                                        </strong>

                                    </div>


                                </div>


                            </c:forEach>


                            <div class="cart-actions">

                                <a
                                    href="${pageContext.request.contextPath}/home">

                                    Continue Shopping

                                </a>


                                <form
                                    action="${pageContext.request.contextPath}/cart"
                                    method="post">

                                    <input
                                        type="hidden"
                                        name="action"
                                        value="clear">


                                    <button
                                        type="submit"
                                        class="clear-cart-button">

                                        Clear Cart

                                    </button>

                                </form>

                            </div>


                        </section>


                        <aside class="cart-summary">


                            <h2>
                                Order Summary
                            </h2>


                            <div class="summary-row">

                                <span>
                                    Items
                                </span>

                                <strong>
                                    ${cartItems.size()}
                                </strong>

                            </div>


                            <div class="summary-row">

                                <span>
                                    Subtotal
                                </span>

                                <strong>
                                    ₹${cartTotal}
                                </strong>

                            </div>


                            <div class="summary-row">

                                <span>
                                    Shipping
                                </span>

                                <strong>
                                    Free
                                </strong>

                            </div>


                            <div class="summary-total">

                                <span>
                                    Total
                                </span>

                                <strong>
                                    ₹${cartTotal}
                                </strong>

                            </div>


                            <a
                                href="${pageContext.request.contextPath}/checkout"
                                class="checkout-button">

                                Proceed to Checkout

                            </a>

                        </aside>


                    </div>


                </c:when>


                <c:otherwise>


                    <div class="empty-cart">

                        <h2>
                            Your Cart is Empty
                        </h2>

                        <p>
                            Discover the latest fashion
                            collection.
                        </p>

                        <a
                            href="${pageContext.request.contextPath}/home">

                            Start Shopping

                        </a>

                    </div>


                </c:otherwise>


            </c:choose>


        </div>

    </main>


    <%@ include file="partials/footer.jsp" %>


</body>

</html>