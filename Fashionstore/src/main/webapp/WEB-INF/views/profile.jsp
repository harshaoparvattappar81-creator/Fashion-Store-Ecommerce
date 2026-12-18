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
        My Profile - Fashion Store
    </title>


    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/profile.css">

</head>


<body>


    <%@ include file="partials/navbar.jsp" %>


    <main class="profile-page">

        <div class="profile-container">


            <div class="profile-heading">

                <p>
                    MY ACCOUNT
                </p>

                <h1>
                    My Profile
                </h1>

            </div>


            <c:if test="${param.updated == 'true'}">

                <div class="profile-success">
                    Profile updated successfully.
                </div>

            </c:if>


            <c:if test="${not empty error}">

                <div class="profile-error">
                    ${error}
                </div>

            </c:if>


            <div class="profile-layout">


                <aside class="profile-menu">

                    <div class="profile-summary">

                        <div class="profile-avatar">
                            ${user.name.substring(0,1)}
                        </div>

                        <h2>
                            ${user.name}
                        </h2>

                        <p>
                            ${user.email}
                        </p>

                    </div>


                    <a class="profile-menu-link active"
                       href="${pageContext.request.contextPath}/profile">

                        Profile

                    </a>


                    <a class="profile-menu-link"
                       href="${pageContext.request.contextPath}/my-orders">

                        My Orders

                    </a>


                    <a class="profile-menu-link"
                       href="${pageContext.request.contextPath}/cart">

                        My Cart

                    </a>


                    <a class="profile-menu-link logout-link"
                       href="${pageContext.request.contextPath}/logout">

                        Logout

                    </a>

                </aside>


                <section class="profile-form-card">


                    <div class="profile-card-heading">

                        <h2>
                            Personal Information
                        </h2>

                        <p>
                            Update your account information.
                        </p>

                    </div>


                    <form
                        action="${pageContext.request.contextPath}/profile"
                        method="post">


                        <div class="profile-form-grid">


                            <div class="profile-field">

                                <label for="name">
                                    Full Name
                                </label>

                                <input
                                    type="text"
                                    id="name"
                                    name="name"
                                    value="${user.name}"
                                    required>

                            </div>


                            <div class="profile-field">

                                <label for="email">
                                    Email
                                </label>

                                <input
                                    type="email"
                                    id="email"
                                    name="email"
                                    value="${user.email}"
                                    required>

                            </div>


                            <div class="profile-field">

                                <label for="phone">
                                    Phone
                                </label>

                                <input
                                    type="tel"
                                    id="phone"
                                    name="phone"
                                    value="${user.phone}"
                                    required>

                            </div>


                            <div class="profile-field profile-full">

                                <label for="address">
                                    Address
                                </label>

                                <textarea
                                    id="address"
                                    name="address"
                                    rows="4"
                                    required>${user.address}</textarea>

                            </div>


                            <div class="profile-field profile-full">

                                <label for="password">
                                    New Password
                                </label>

                                <input
                                    type="password"
                                    id="password"
                                    name="password"
                                    placeholder="Leave blank to keep current password">

                                <small>
                                    Enter a new password only if you want
                                    to change it.
                                </small>

                            </div>

                        </div>


                        <div class="profile-form-actions">

                            <button
                                type="submit"
                                class="save-profile-button">

                                Save Changes

                            </button>

                        </div>


                    </form>

                </section>


            </div>

        </div>

    </main>


    <%@ include file="partials/footer.jsp" %>


</body>

</html>