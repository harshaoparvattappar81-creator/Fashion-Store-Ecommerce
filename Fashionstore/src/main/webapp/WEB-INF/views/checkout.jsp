<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Checkout - Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/checkout.css">

</head>

<body>

    <%@ include file="partials/navbar.jsp" %>


    <main class="checkout-page">

        <div class="checkout-container">

            <div class="checkout-heading">

                <p>CHECKOUT</p>

                <h1>Complete Your Order</h1>

            </div>


            <c:if test="${not empty error}">

                <div class="checkout-error">
                    ${error}
                </div>

            </c:if>


            <div class="checkout-layout">


                <section class="checkout-details">

                    <div class="checkout-card">

                        <h2>
                            Delivery Information
                        </h2>

                        <div class="customer-info">

                            <div>
                                <span>Name</span>
                                <strong>${user.name}</strong>
                            </div>

                            <div>
                                <span>Email</span>
                                <strong>${user.email}</strong>
                            </div>

                            <div>
                                <span>Phone</span>
                                <strong>${user.phone}</strong>
                            </div>

                            <div>
                                <span>Address</span>
                                <strong>${user.address}</strong>
                            </div>

                        </div>

                    </div>


                    <div class="checkout-card">

                        <h2>
                            Payment Method
                        </h2>

                        <form
                            action="${pageContext.request.contextPath}/checkout"
                            method="post">

                            <label class="payment-option">

                                <input
                                    type="radio"
                                    name="paymentMethod"
                                    value="COD"
                                    required>

                                <div>
                                    <strong>
                                        Cash on Delivery
                                    </strong>

                                    <span>
                                        Pay when your order arrives.
                                    </span>
                                </div>

                            </label>


                            <label class="payment-option">

                                <input
                                    type="radio"
                                    name="paymentMethod"
                                    value="UPI"
                                    required>

                                <div>
                                    <strong>
                                        UPI
                                    </strong>

                                    <span>
                                        Demo UPI payment option.
                                    </span>
                                </div>

                            </label>


                            <button
                                type="submit"
                                class="place-order-button">

                                Place Order

                            </button>

                        </form>

                    </div>

                </section>


                <aside class="checkout-summary">

                    <h2>
                        Order Summary
                    </h2>


                    <c:forEach var="item"
                               items="${cartItems}">

                        <div class="summary-item">

                            <div>

                                <strong>
                                    ${item.productName}
                                </strong>

                                <span>
                                    Size: ${item.size}
                                    × ${item.quantity}
                                </span>

                            </div>

                            <strong>
                                ₹${item.subtotal}
                            </strong>

                        </div>

                    </c:forEach>


                    <div class="summary-total">

                        <span>
                            Total
                        </span>

                        <strong>
                            ₹${cartTotal}
                        </strong>

                    </div>

                </aside>

            </div>

        </div>

    </main>


    <%@ include file="partials/footer.jsp" %>

</body>

</html>