package com.asset.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String rollno = request.getParameter("rollno");
        String password = request.getParameter("password");

        // Basic login validation: Roll number == password
        if (rollno.equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("rollno", rollno);
            response.sendRedirect("home.jsp");
        } else {
            response.sendRedirect("login.html?error=Invalid Roll Number or Password");
        }
    }
}
