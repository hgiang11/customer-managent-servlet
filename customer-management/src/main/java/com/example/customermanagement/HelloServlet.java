package com.example.customermanagement;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "CustomerServlet", urlPatterns = "/customers")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + message + "</h1>");
        out.println("<a href='CustomerServlet'>Go to Customer List</a>"); // Link dẫn đến Servlet quản lý khách hàng của bạn
        out.println("</body></html>");
    }

    public void destroy() {
    }
}