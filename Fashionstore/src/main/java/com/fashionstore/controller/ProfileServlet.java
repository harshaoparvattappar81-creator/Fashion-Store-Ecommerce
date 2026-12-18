package com.fashionstore.controller;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAOImpl();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );

            return;
        }

        User sessionUser =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        if (sessionUser == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );

            return;
        }

        User user =
                userDAO.getUserById(
                        sessionUser.getUserId()
                );

        if (user == null) {

            session.invalidate();

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );

            return;
        }

        session.setAttribute(
                "loggedInUser",
                user
        );

        request.setAttribute(
                "user",
                user
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/profile.jsp"
        ).forward(
                request,
                response
        );
    }


    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );

            return;
        }

        User loggedInUser =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        if (loggedInUser == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );

            return;
        }


        String name =
                request.getParameter("name");

        String email =
                request.getParameter("email");

        String phone =
                request.getParameter("phone");

        String address =
                request.getParameter("address");

        String password =
                request.getParameter("password");


        if (name == null || name.isBlank()
                || email == null || email.isBlank()
                || phone == null || phone.isBlank()
                || address == null || address.isBlank()) {

            request.setAttribute(
                    "error",
                    "Name, email, phone and address are required."
            );

            request.setAttribute(
                    "user",
                    loggedInUser
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/profile.jsp"
            ).forward(
                    request,
                    response
            );

            return;
        }


        /*
         * Check whether another user already has
         * this email.
         */
        User existingUser =
                userDAO.getUserByEmail(email);

        if (existingUser != null
                && existingUser.getUserId()
                != loggedInUser.getUserId()) {

            request.setAttribute(
                    "error",
                    "Email is already used by another account."
            );

            request.setAttribute(
                    "user",
                    loggedInUser
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/profile.jsp"
            ).forward(
                    request,
                    response
            );

            return;
        }


        loggedInUser.setName(name);
        loggedInUser.setEmail(email);
        loggedInUser.setPhone(phone);
        loggedInUser.setAddress(address);


        /*
         * Change password only if the user
         * entered a new password.
         */
        if (password != null
                && !password.isBlank()) {

            loggedInUser.setPassword(password);
        }


        boolean updated =
                userDAO.updateUser(
                        loggedInUser
                );


        if (updated) {

            session.setAttribute(
                    "loggedInUser",
                    loggedInUser
            );

            response.sendRedirect(
                    request.getContextPath()
                    + "/profile?updated=true"
            );

        } else {

            request.setAttribute(
                    "error",
                    "Unable to update profile."
            );

            request.setAttribute(
                    "user",
                    loggedInUser
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/profile.jsp"
            ).forward(
                    request,
                    response
            );
        }
    }
}