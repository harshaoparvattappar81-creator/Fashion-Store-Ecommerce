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
        Order Confirmed - Fashion Store
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/orders.css">

</head>

<body>

    <%@ include file="partials/navbar.jsp" %>

    <main class="confirmation-page">

        <div class="confirmation-card">

            <div class="confirmation-icon">
                ✓
            </div>

            <p class="confirmation-label">
                ORDER SUCCESSFUL
            </p>

            <h1>
                Thank You!
            </h1>

            <p class="confirmation-text">
                Your order has been placed successfully.
            </p>

            <div class="order-number">

                <span>
                    Order ID
                </span>

                <strong>
                    #${order.orderId}
                </strong>

            </div>

            <div class="confirmation-info">

                <div>
                    <span>Status</span>
                    <strong>${order.orderStatus}</strong>
                </div>

                <div>
                    <span>Payment</span>
                    <strong>${order.paymentMethod}</strong>
                </div>

                <div>
                    <span>Total</span>
                    <strong>₹${order.totalAmount}</strong>
                </div>

            </div>

            <div class="confirmation-actions">

                <a href="${pageContext.request.contextPath}/my-orders"
                   class="primary-order-button">
                    View My Orders
                </a>

                <a href="${pageContext.request.contextPath}/home"
                   class="secondary-order-button">
                    Continue Shopping
                </a>

            </div>

        </div>

    </main>

    <%@ include file="partials/footer.jsp" %>

</body>

</html>