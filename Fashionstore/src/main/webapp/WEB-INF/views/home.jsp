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

    <title>Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/home.css">

</head>

<body>

    <div class="top-bar">
        Free shipping on standard orders over ₹1000
    </div>


    <%@ include file="partials/navbar.jsp" %>


   <!-- =================================================
         HERO
         ================================================= -->

    <section class="hero-section">


        <div class="hero-content">

            <span class="hero-subtitle">
                New Collection
            </span>


            <h1>

                Discover Your
                <span>Style</span>

            </h1>


            <p>

                Explore the latest fashion trends,
                timeless styles and everyday essentials
                for everyone.

            </p>


            <a href="${pageContext.request.contextPath}/home#products"
               class="hero-button">

                Shop Now

            </a>

        </div>



        <!-- =================================================
     HERO IMAGE
     ================================================= -->

<div class="hero-image">

    <img
        src="${pageContext.request.contextPath}/assets/images/hero.png"
        alt="Fashion Collection"
        onerror="this.style.display='none';">

</div>


    </section>


    <!-- CATEGORIES -->

    <section class="category-section">

        <div class="section-title">

            <p>EXPLORE</p>

            <h2>
                Shop By Category
            </h2>

        </div>


        <div class="category-grid">

            <c:forEach var="category"
                       items="${categories}">

                <a
                    href="${pageContext.request.contextPath}/home?category=${category.categoryId}"
                    class="category-card">

                    <div class="category-card-content">

                        <span>
                            SHOP
                        </span>

                        <h3>
                            ${category.categoryName}
                        </h3>

                        <p>
                            Explore Collection
                        </p>

                    </div>

                </a>

            </c:forEach>

        </div>

    </section>


    <!-- PRODUCTS -->

    <section class="products-section"
             id="products">

        <div class="products-header">

            <div class="section-title">

                <p>OUR COLLECTION</p>

                <h2>
                    Fashion Collection
                </h2>

            </div>


            <div class="product-count">

                <c:choose>

                    <c:when test="${not empty products}">
                        ${products.size()} Products
                    </c:when>

                    <c:otherwise>
                        0 Products
                    </c:otherwise>

                </c:choose>

            </div>

        </div>


        <!-- FILTERS -->

        <form
            action="${pageContext.request.contextPath}/home"
            method="get"
            class="filter-form">


            <div class="filter-field">

                <label for="search">
                    Search
                </label>

                <input
                    type="text"
                    id="search"
                    name="search"
                    value="${selectedSearch}"
                    placeholder="Search products">

            </div>


            <div class="filter-field">

                <label for="category">
                    Category
                </label>

                <select
                    id="category"
                    name="category">

                    <option value="">
                        All Categories
                    </option>

                    <c:forEach
                        var="category"
                        items="${categories}">

                        <option
                            value="${category.categoryId}"
                            <c:if test="${selectedCategory == category.categoryId}">
                                selected
                            </c:if>>

                            ${category.categoryName}

                        </option>

                    </c:forEach>

                </select>

            </div>


            <div class="filter-field">

                <label for="size">
                    Size
                </label>

                <select
                    id="size"
                    name="size">

                    <option value="">
                        All Sizes
                    </option>

                    <option value="S"
                        <c:if test="${selectedSize == 'S'}">
                            selected
                        </c:if>>
                        S
                    </option>

                    <option value="M"
                        <c:if test="${selectedSize == 'M'}">
                            selected
                        </c:if>>
                        M
                    </option>

                    <option value="L"
                        <c:if test="${selectedSize == 'L'}">
                            selected
                        </c:if>>
                        L
                    </option>

                    <option value="XL"
                        <c:if test="${selectedSize == 'XL'}">
                            selected
                        </c:if>>
                        XL
                    </option>

                    <option value="Free Size"
                        <c:if test="${selectedSize == 'Free Size'}">
                            selected
                        </c:if>>
                        Free Size
                    </option>

                    <option value="28"
                        <c:if test="${selectedSize == '28'}">
                            selected
                        </c:if>>
                        28
                    </option>

                    <option value="30"
                        <c:if test="${selectedSize == '30'}">
                            selected
                        </c:if>>
                        30
                    </option>

                    <option value="32"
                        <c:if test="${selectedSize == '32'}">
                            selected
                        </c:if>>
                        32
                    </option>

                    <option value="34"
                        <c:if test="${selectedSize == '34'}">
                            selected
                        </c:if>>
                        34
                    </option>

                    <option value="36"
                        <c:if test="${selectedSize == '36'}">
                            selected
                        </c:if>>
                        36
                    </option>

                    <option value="5"
                        <c:if test="${selectedSize == '5'}">
                            selected
                        </c:if>>
                        5
                    </option>

                    <option value="6"
                        <c:if test="${selectedSize == '6'}">
                            selected
                        </c:if>>
                        6
                    </option>

                    <option value="7"
                        <c:if test="${selectedSize == '7'}">
                            selected
                        </c:if>>
                        7
                    </option>

                    <option value="8"
                        <c:if test="${selectedSize == '8'}">
                            selected
                        </c:if>>
                        8
                    </option>

                    <option value="9"
                        <c:if test="${selectedSize == '9'}">
                            selected
                        </c:if>>
                        9
                    </option>

                    <option value="10"
                        <c:if test="${selectedSize == '10'}">
                            selected
                        </c:if>>
                        10
                    </option>

                </select>

            </div>


            <div class="filter-field">

                <label for="minPrice">
                    Min Price
                </label>

                <input
                    type="number"
                    id="minPrice"
                    name="minPrice"
                    min="0"
                    value="${selectedMinPrice}"
                    placeholder="₹ Min">

            </div>


            <div class="filter-field">

                <label for="maxPrice">
                    Max Price
                </label>

                <input
                    type="number"
                    id="maxPrice"
                    name="maxPrice"
                    min="0"
                    value="${selectedMaxPrice}"
                    placeholder="₹ Max">

            </div>


            <div class="filter-field">

                <label for="sortBy">
                    Sort By
                </label>

                <select
                    id="sortBy"
                    name="sortBy">

                    <option value="">
                        Default
                    </option>

                    <option value="newest"
                        <c:if test="${selectedSort == 'newest'}">
                            selected
                        </c:if>>
                        Newest
                    </option>

                    <option value="priceAsc"
                        <c:if test="${selectedSort == 'priceAsc'}">
                            selected
                        </c:if>>
                        Price: Low to High
                    </option>

                    <option value="priceDesc"
                        <c:if test="${selectedSort == 'priceDesc'}">
                            selected
                        </c:if>>
                        Price: High to Low
                    </option>

                </select>

            </div>


            <button
                type="submit"
                class="apply-button">

                Apply

            </button>


            <a
                href="${pageContext.request.contextPath}/home"
                class="clear-button">

                Clear

            </a>

        </form>


        <!-- PRODUCT GRID -->

        <div class="product-grid">

            <c:choose>

                <c:when test="${not empty products}">

                    <c:forEach
                        var="product"
                        items="${products}">


                        <div class="product-card">


                            <a
                                href="${pageContext.request.contextPath}/product-details?id=${product.productId}"
                                class="product-image">


                                <c:choose>

                                    <c:when test="${not empty product.imageUrl}">

                                        <img
                                            src="${pageContext.request.contextPath}/assets/${product.imageUrl}"
                                            alt="${product.productName}"
                                            loading="lazy">

                                    </c:when>


                                    <c:otherwise>

                                        <div class="image-placeholder">

                                            <span>
                                                FASHION STORE
                                            </span>

                                        </div>

                                    </c:otherwise>

                                </c:choose>


                            </a>


                            <div class="product-info">

                                <span class="product-label">
                                    FASHION
                                </span>


                                <h3>
                                    ${product.productName}
                                </h3>


                                <p class="product-description">
                                    ${product.description}
                                </p>


                                <p class="product-price">
                                    ₹${product.price}
                                </p>


                                <a
                                    href="${pageContext.request.contextPath}/product-details?id=${product.productId}"
                                    class="view-product-button">

                                    View Product

                                </a>

                            </div>

                        </div>


                    </c:forEach>

                </c:when>


                <c:otherwise>

                    <div class="no-products">

                        <h3>
                            No Products Found
                        </h3>

                        <p>
                            There are currently no products
                            matching your selection.
                        </p>

                        <a
                            href="${pageContext.request.contextPath}/home">

                            View All Products

                        </a>

                    </div>

                </c:otherwise>

            </c:choose>

        </div>

    </section>


    <%@ include file="partials/footer.jsp" %>

</body>

</html>