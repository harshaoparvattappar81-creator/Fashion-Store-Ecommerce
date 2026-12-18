package com.fashionstore.controller;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Category;
import com.fashionstore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProductDAO productDAO;
    private CategoryDAO categoryDAO;

    @Override
    public void init() throws ServletException {

        productDAO = new ProductDAOImpl();
        categoryDAO = new CategoryDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            /*
             * Read filter parameters
             */
            String search = request.getParameter("search");
            String categoryParam = request.getParameter("category");
            String size = request.getParameter("size");
            String minPriceParam = request.getParameter("minPrice");
            String maxPriceParam = request.getParameter("maxPrice");
            String sortBy = request.getParameter("sortBy");


            /*
             * Convert category
             */
            Integer categoryId = null;

            if (categoryParam != null
                    && !categoryParam.trim().isEmpty()) {

                try {

                    categoryId = Integer.parseInt(categoryParam);

                } catch (NumberFormatException e) {

                    categoryId = null;
                }
            }


            /*
             * Convert minimum price
             */
            BigDecimal minPrice = null;

            if (minPriceParam != null
                    && !minPriceParam.trim().isEmpty()) {

                try {

                    minPrice = new BigDecimal(minPriceParam);

                } catch (NumberFormatException e) {

                    minPrice = null;
                }
            }


            /*
             * Convert maximum price
             */
            BigDecimal maxPrice = null;

            if (maxPriceParam != null
                    && !maxPriceParam.trim().isEmpty()) {

                try {

                    maxPrice = new BigDecimal(maxPriceParam);

                } catch (NumberFormatException e) {

                    maxPrice = null;
                }
            }


            /*
             * Get products using all filters
             */
            List<Product> products =
                    productDAO.getFilteredProducts(
                            categoryId,
                            search,
                            size,
                            minPrice,
                            maxPrice,
                            sortBy
                    );


            /*
             * Get categories
             */
            List<Category> categories =
                    categoryDAO.getAllCategories();


            /*
             * Send data to JSP
             */
            request.setAttribute("products", products);

            request.setAttribute("categories", categories);


            /*
             * Preserve filter values
             */
            request.setAttribute(
                    "selectedSearch",
                    search
            );

            request.setAttribute(
                    "selectedCategory",
                    categoryId
            );

            request.setAttribute(
                    "selectedSize",
                    size
            );

            request.setAttribute(
                    "selectedMinPrice",
                    minPriceParam
            );

            request.setAttribute(
                    "selectedMaxPrice",
                    maxPriceParam
            );

            request.setAttribute(
                    "selectedSort",
                    sortBy
            );


            /*
             * Forward to JSP
             */
            request.getRequestDispatcher(
                    "/WEB-INF/views/home.jsp"
            ).forward(request, response);


        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "errorMessage",
                    "Unable to load the Fashion Store home page."
            );

            request.setAttribute(
                    "products",
                    java.util.Collections.emptyList()
            );

            request.setAttribute(
                    "categories",
                    java.util.Collections.emptyList()
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/home.jsp"
            ).forward(request, response);
        }
    }
}