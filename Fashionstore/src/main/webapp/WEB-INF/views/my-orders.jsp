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
        My Orders - Fashion Store
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/orders.css">

</head>

<body>

    <%@ include file="partials/navbar.jsp" %>

    <main class="orders-page">

        <div class="orders-container">

            <div class="orders-heading">

                <p>
                    MY ACCOUNT
                </p>

                <h1>
                    My Orders
                </h1>

            </div>


            <c:choose>

                <c:when test="${not empty orders}">

                    <div class="orders-list">

                        <c:forEach var="order"
                                   items="${orders}">

                            <div class="order-card">

                                <div class="order-card-top">

                                    <div>

                                        <span class="order-label">
                                            ORDER ID
                                        </span>

                                        <h2>
                                            #${order.orderId}
                                        </h2>

                                    </div>


                                    <span class="order-status">
                                        ${order.orderStatus}
                                    </span>

                                </div>


                                <div class="order-card-info">

                                    <div>

                                        <span>
                                            Order Date
                                        </span>

                                        <strong>
                                            ${order.orderDate}
                                        </strong>

                                    </div>


                                    <div>

                                        <span>
                                            Payment
                                        </span>

                                        <strong>
                                            ${order.paymentMethod}
                                        </strong>

                                    </div>


                                    <div>

                                        <span>
                                            Total
                                        </span>

                                        <strong>
                                            ₹${order.totalAmount}
                                        </strong>

                                    </div>

                                </div>


                                <div class="order-card-bottom">

                                    <a
                                        href="${pageContext.request.contextPath}/order-details?id=${order.orderId}"
                                        class="view-order-button">

                                        View Details

                                    </a>

                                </div>

                            </div>

                        </c:forEach>

                    </div>

                </c:when>


                <c:otherwise>

                    <div class="no-orders">

                        <h2>
                            No Orders Yet
                        </h2>

                        <p>
                            Your completed orders will appear here.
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