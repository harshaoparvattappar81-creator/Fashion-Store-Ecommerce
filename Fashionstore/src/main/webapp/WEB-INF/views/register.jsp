<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Create Account - Fashion Store</title>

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

                <p>FASHION STORE</p>

                <h1>Create Account</h1>

                <span>
                    Join Fashion Store today.
                </span>

            </div>


            <%
                String error =
                    (String) request.getAttribute("error");
            %>

            <% if (error != null) { %>

                <div class="error-message">
                    <%= error %>
                </div>

            <% } %>


            <form action="${pageContext.request.contextPath}/register"
                  method="post">

                <div class="form-group">

                    <label>Name</label>

                    <input type="text"
                           name="name"
                           required>

                </div>


                <div class="form-group">

                    <label>Email</label>

                    <input type="email"
                           name="email"
                           required>

                </div>


                <div class="form-group">

                    <label>Phone</label>

                    <input type="tel"
                           name="phone"
                           required>

                </div>


                <div class="form-group">

                    <label>Address</label>

                    <textarea name="address"
                              rows="3"
                              required></textarea>

                </div>


                <div class="form-group">

                    <label>Password</label>

                    <input type="password"
                           name="password"
                           required>

                </div>


                <button type="submit"
                        class="auth-button">
                    Create Account
                </button>

            </form>


            <p class="auth-footer">

                Already have an account?

                <a href="${pageContext.request.contextPath}/login">
                    Login
                </a>

            </p>

        </div>

    </main>


    <%@ include file="partials/footer.jsp" %>

</body>

</html>