<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<header class="navbar">

    <div class="logo">

        <a href="${pageContext.request.contextPath}/home">

            FASHION<span>STORE</span>

        </a>

    </div>


    <nav class="nav-menu">

        <a href="${pageContext.request.contextPath}/home">
            Home
        </a>

        <a href="${pageContext.request.contextPath}/home#products">
            Shop
        </a>

    </nav>


    <div class="nav-actions">

        <c:choose>

            <c:when test="${not empty sessionScope.loggedInUser}">

                <a href="${pageContext.request.contextPath}/profile">
                    Profile
                </a>

                <a href="${pageContext.request.contextPath}/my-orders">
                    Orders
                </a>

                <a href="${pageContext.request.contextPath}/cart">
                    Cart
                </a>

                <a href="${pageContext.request.contextPath}/logout">
                    Logout
                </a>

            </c:when>


            <c:otherwise>

                <a href="${pageContext.request.contextPath}/login">
                    Login
                </a>

                <a href="${pageContext.request.contextPath}/register">
                    Register
                </a>

                <a href="${pageContext.request.contextPath}/cart">
                    Cart
                </a>

            </c:otherwise>

        </c:choose>

    </div>

</header>