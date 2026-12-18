<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Login - Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/auth.css">

</head>

<body>

    <%@ include file="partials/navbar.jsp" %>

    <main class="auth-page">

        <div class="auth-card">

            <div class="auth-heading">

                <p>WELCOME BACK</p>

                <h1>Login</h1>

                <span>
                    Sign in to continue shopping.
                </span>

            </div>


            <%
                String error =
                    (String) request.getAttribute("error");

                String registered =
                    request.getParameter("registered");
            %>


            <% if ("true".equals(registered)) { %>

                <div class="success-message">
                    Registration successful. Please login.
                </div>

            <% } %>


            <% if (error != null) { %>

                <div class="error-message">
                    <%= error %>
                </div>

            <% } %>


            <form action="${pageContext.request.contextPath}/login"
                  method="post">

                <div class="form-group">

                    <label>Email</label>

                    <input type="email"
                           name="email"
                           required>

                </div>


                <div class="form-group">

                    <label>Password</label>

                    <input type="password"
                           name="password"
                           required>

                </div>


                <button type="submit"
                        class="auth-button">
                    Login
                </button>

            </form>


            <p class="auth-footer">

                Don't have an account?

                <a href="${pageContext.request.contextPath}/register">
                    Create Account
                </a>

            </p>

        </div>

    </main>


    <%@ include file="partials/footer.jsp" %>

</body>

</html>