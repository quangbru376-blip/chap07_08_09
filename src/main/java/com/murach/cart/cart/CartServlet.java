package com.murach.cart.cart;

import com.murach.cart.business.Cart;
import com.murach.cart.business.LineItem;
import com.murach.cart.business.Product;
import com.murach.cart.data.ProductIO;
import java.io.*;
import java.util.ArrayList;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext sc = getServletContext();
        HttpSession session = request.getSession();

        String action = request.getParameter("action");
        if (action == null) {
            action = "cart";
        }

        String url = "/cartPages/index.jsp";
        if ("shop".equals(action)) {
            ensureProductsLoaded(sc, session);
            url = "/cartPages/index.jsp";
        } else if ("cart".equals(action)) {
            String productCode = request.getParameter("productCode");
            String quantityString = request.getParameter("quantity");

            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
            }

            if (productCode != null && !productCode.isEmpty()) {
                int quantity;
                try {
                    quantity = Integer.parseInt(quantityString);
                    if (quantity < 0) {
                        quantity = 1;
                    }
                } catch (NumberFormatException nfe) {
                    quantity = 1;
                }

                String path = sc.getRealPath("/WEB-INF/products.txt");
                Product product = ProductIO.getProduct(productCode, path);

                if (product != null) {
                    LineItem lineItem = new LineItem();
                    lineItem.setProduct(product);
                    lineItem.setQuantity(quantity);
                    if (quantity > 0) {
                        cart.addItem(lineItem);
                    } else {
                        cart.removeItem(lineItem);
                    }
                }
            }

            session.setAttribute("cart", cart);
            url = "/cartPages/yourCart.jsp";
        } else if ("checkOut".equalsIgnoreCase(action)) {
            url = "/cartPages/checkOut.jsp";
        } else if ("back".equals(action)) {
            session.removeAttribute("cart");
            ensureProductsLoaded(sc, session);
            url = "/cartPages/index.jsp";
        }

        sc.getRequestDispatcher(url)
                .forward(request, response);
    }

    private void ensureProductsLoaded(ServletContext sc, HttpSession session) {
        if (session.getAttribute("products") == null) {
            String path = sc.getRealPath("/WEB-INF/products.txt");
            ArrayList<Product> products = ProductIO.getProducts(path);
            session.setAttribute("products", products);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
