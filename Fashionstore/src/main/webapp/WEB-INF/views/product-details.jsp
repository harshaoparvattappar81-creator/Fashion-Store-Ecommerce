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

    <title>${product.productName} - Fashion Store</title>


    <!-- COMMON CSS -->

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">


    <!-- PRODUCT DETAILS CSS -->

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/product-details.css">

</head>


<body>


    <!-- =====================================================
         TOP BAR
         ===================================================== -->

    <div class="top-bar">

        Free shipping on standard orders over ₹1000

    </div>


    <!-- =====================================================
         NAVBAR
         ===================================================== -->

    <%@ include file="partials/navbar.jsp" %>



    <!-- =====================================================
         PRODUCT DETAILS
         ===================================================== -->

    <main class="product-details-page">


        <div class="product-details-container">


            <!-- =================================================
                 PRODUCT IMAGE
                 ================================================= -->

            <div class="details-image">

                <c:choose>

                    <c:when test="${not empty product.imageUrl}">

                        <img
                            src="${pageContext.request.contextPath}/assets/${product.imageUrl}"
                            alt="${product.productName}">

                    </c:when>


                    <c:otherwise>

                        <div class="details-image-placeholder">

                            FASHION STORE

                        </div>

                    </c:otherwise>

                </c:choose>

            </div>



            <!-- =================================================
                 PRODUCT CONTENT
                 ================================================= -->

            <div class="details-content">


                <p class="details-label">

                    FASHION STORE

                </p>


                <h1>

                    ${product.productName}

                </h1>


                <p class="details-price">

                    ₹${product.price}

                </p>


                <p class="details-description">

                    ${product.description}

                </p>



                <!-- =================================================
                     ADD TO CART FORM
                     ================================================= -->

                <form
                    action="${pageContext.request.contextPath}/cart"
                    method="post">


                    <input
                        type="hidden"
                        name="action"
                        value="add">


                    <input
                        type="hidden"
                        name="productId"
                        value="${product.productId}">



                    <!-- =================================================
                         SIZE
                         ================================================= -->

                    <div class="size-section">

                        <label>

                            Select Size

                        </label>


                        <div class="size-options">


                            <c:forEach
                                var="variant"
                                items="${variants}">


                                <c:choose>


                                    <c:when test="${variant.stock > 0}">

                                        <label class="size-option">

                                            <input
                                                type="radio"
                                                name="variantId"
                                                value="${variant.variantId}"
                                                required>

                                            <span>

                                                ${variant.size}

                                            </span>

                                        </label>

                                    </c:when>


                                    <c:otherwise>

                                        <span class="size-option disabled">

                                            ${variant.size}

                                        </span>

                                    </c:otherwise>


                                </c:choose>


                            </c:forEach>


                        </div>

                    </div>



                    <!-- =================================================
                         QUANTITY
                         ================================================= -->

                    <div class="quantity-section">

                        <label for="quantity">

                            Quantity

                        </label>


                        <input
                            type="number"
                            id="quantity"
                            name="quantity"
                            value="1"
                            min="1"
                            max="10"
                            required>

                    </div>



                    <!-- =================================================
                         ADD TO CART
                         ================================================= -->

                    <button
                        type="submit"
                        class="add-cart-button">

                        Add to Cart

                    </button>


                </form>


            </div>


        </div>


    </main>



    <!-- =====================================================
         FOOTER
         ===================================================== -->

    <%@ include file="partials/footer.jsp" %>


</body>

</html>