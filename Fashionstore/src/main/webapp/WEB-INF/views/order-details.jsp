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
        Order Details - Fashion Store
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/orders.css">

</head>

<body>

    <%@ include file="partials/navbar.jsp" %>

    <main class="order-details-page">

        <div class="order-details-container">

            <div class="order-details-heading">

                <p>
                    ORDER DETAILS
                </p>

                <h1>
                    Order #${order.orderId}
                </h1>

                <span class="order-status large-status">
                    ${order.orderStatus}
                </span>

            </div>


            <div class="order-details-layout">


                <section class="order-products">

                    <h2>
                        Ordered Items
                    </h2>


                    <c:forEach var="item"
                               items="${orderItems}">

                        <div class="ordered-item">

                            <div>

                                <p class="ordered-item-name">
                                    ${item.productName}
                                </p>

                                <p>
                                    Size:
                                    ${item.size}
                                </p>

                                <p>
                                    Quantity:
                                    ${item.quantity}
                                </p>

                            </div>


                            <div class="ordered-item-price">

                                <span>
                                    ₹${item.unitPrice}
                                </span>

                                <strong>
                                    ₹${item.subtotal}
                                </strong>

                            </div>

                        </div>

                    </c:forEach>

                </section>


                <aside class="order-info-card">

                    <h2>
                        Order Information
                    </h2>


                    <div class="order-info-row">

                        <span>
                            Order Date
                        </span>

                        <strong>
                            ${order.orderDate}
                        </strong>

                    </div>


                    <div class="order-info-row">

                        <span>
                            Payment
                        </span>

                        <strong>
                            ${order.paymentMethod}
                        </strong>

                    </div>


                    <div class="order-info-row">

                        <span>
                            Shipping Address
                        </span>

                        <strong>
                            ${order.shippingAddress}
                        </strong>

                    </div>


                    <div class="order-info-total">

                        <span>
                            Total
                        </span>

                        <strong>
                            ₹${order.totalAmount}
                        </strong>

                    </div>

                </aside>

            </div>


            <a
                href="${pageContext.request.contextPath}/my-orders"
                class="back-orders">

                ← Back to My Orders

            </a>

        </div>

    </main>


    <%@ include file="partials/footer.jsp" %>

</body>

</html>