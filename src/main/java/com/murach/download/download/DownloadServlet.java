package com.murach.download.download;

import com.murach.download.business.Product;
import com.murach.download.business.User;
import com.murach.download.data.ProductIO;
import com.murach.download.data.UserIO;
import com.murach.download.util.CookieUtil;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class DownloadServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url = "/downloadPages/index.jsp";
        if ("viewAlbums".equals(action)) {
            url = "/downloadPages/index.jsp";
        } else if ("checkUser".equals(action)) {
            url = checkUser(request, response);
        } else if ("viewCookies".equals(action)) {
            url = "/downloadPages/view_cookies.jsp";
        } else if ("deleteCookies".equals(action)) {
            url = deleteCookies(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");

        String url = "/downloadPages/index.jsp";
        if ("registerUser".equals(action)) {
            url = registerUser(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    private String checkUser(HttpServletRequest request,
            HttpServletResponse response) {

        String productCode = request.getParameter("productCode");
        if (productCode == null || productCode.isEmpty()) {
            return "/downloadPages/index.jsp";
        }

        HttpSession session = request.getSession();

        ServletContext sc = getServletContext();
        String productPath = sc.getRealPath("/WEB-INF/products.txt");
        Product product = ProductIO.getProduct(productCode, productPath);
        if (product == null) {
            return "/downloadPages/index.jsp";
        }
        session.setAttribute("product", product);
        session.setAttribute("productCode", product.getCode());

        User user = (User) session.getAttribute("user");

        String url;
        if (user == null) {
            Cookie[] cookies = request.getCookies();
            String emailAddress = CookieUtil.getCookieValue(cookies, "userEmail");
            if (emailAddress == null || emailAddress.isEmpty()) {
                emailAddress = CookieUtil.getCookieValue(cookies, "emailCookie");
            }

            if (emailAddress == null || emailAddress.isEmpty()) {
                url = "/downloadPages/register.jsp";
            } else {
                String path = sc.getRealPath("/WEB-INF/EmailList.txt");
                user = UserIO.getUser(emailAddress, path);
                if (user == null) {
                    url = "/downloadPages/register.jsp";
                } else {
                    session.setAttribute("user", user);
                    url = "/downloadPages/" + product.getCode() + "_download.jsp";
                }
            }
        } else {
            url = "/downloadPages/" + product.getCode() + "_download.jsp";
        }
        return url;
    }

    private String registerUser(HttpServletRequest request,
            HttpServletResponse response) {

        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");

        User user = new User();
        user.setEmail(email);
        user.setFirstName(firstName);
        user.setLastName(lastName);

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/EmailList.txt");
        UserIO.add(user, path);

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        Cookie emailCookie = new Cookie("userEmail", email);
        emailCookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        emailCookie.setPath("/");
        response.addCookie(emailCookie);

        Cookie firstNameCookie = new Cookie("firstNameCookie", firstName);
        firstNameCookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        firstNameCookie.setPath("/");
        response.addCookie(firstNameCookie);

        Product product = (Product) session.getAttribute("product");
        if (product == null || product.getCode() == null || product.getCode().isEmpty()) {
            return "/downloadPages/index.jsp";
        }
        return "/downloadPages/" + product.getCode() + "_download.jsp";
    }

    private String deleteCookies(HttpServletRequest request,
            HttpServletResponse response) {

        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setMaxAge(0);
                cookie.setPath("/");
                response.addCookie(cookie);
            }
        }
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.removeAttribute("user");
        }
        return "/downloadPages/delete_cookies.jsp";
    }
}
