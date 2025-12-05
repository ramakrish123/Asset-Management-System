package com.asset.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.asset.dao.AssetDAO;

@WebServlet("/AddAssetServlet")
public class AddAssetServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handles GET Requests
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect to add asset form when accessed via GET
        response.sendRedirect("addAssetForm.html");
    }

    // Handles POST Requests (Form Submission)
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get data from form
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String valueStr = request.getParameter("value");

        double value = 0.0;
        if (valueStr != null && !valueStr.isEmpty()) {
            try {
                value = Double.parseDouble(valueStr);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                response.sendRedirect("addAssetForm.html?error=invalid_value");
                return;
            }
        }

        // Add asset to database (your existing logic)
        boolean success = AssetDAO.addAsset(name, description, value);

        if (success) {
            response.sendRedirect("ViewAssetServlet");
        } else {
            response.sendRedirect("addAssetForm.html?error=insert_failed");
        }
    }
}
