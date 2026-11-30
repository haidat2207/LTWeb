package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/download")
public class DownloadServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }
        String url = "/index.jsp";

        if (action.equals("checkUser")) {
            // lưu album vừa bấm để dùng sau khi đăng ký
            String code = request.getParameter("productCode");
            request.getSession().setAttribute("productCode", code);

            // tìm cookie userEmail
            String email = null;
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie c : cookies) {
                    if (c.getName().equals("userEmail")) {
                        email = c.getValue();
                    }
                }
            }
            if (email == null || email.isEmpty()) {
                url = "/ch09/register.jsp";
            } else {
                url = "/ch09/download.jsp";
            }
        } else if (action.equals("viewCookies")) {
            url = "/ch09/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie c : cookies) {
                    c.setMaxAge(0);         // hết hạn ngay = xóa
                    c.setPath("/");
                    response.addCookie(c);
                }
            }
            url = "/ch09/delete_cookies.jsp";
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("registerUser".equals(action)) {
            String email = request.getParameter("email");

            // Bước 9: tên "userEmail", sống 3 năm
            Cookie c = new Cookie("userEmail", email);
            c.setMaxAge(60 * 60 * 24 * 365 * 3);
            c.setPath("/");
            response.addCookie(c);

            getServletContext().getRequestDispatcher("/ch09/download.jsp")
                    .forward(request, response);
        } else {
            doGet(request, response);
        }
    }
}