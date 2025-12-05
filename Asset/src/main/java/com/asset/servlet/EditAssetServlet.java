package com.asset.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.asset.dao.AssetDAO;
import com.asset.model.Asset;

@WebServlet("/EditAssetServlet")
public class EditAssetServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String assetIdStr = request.getParameter("asset_id");
        
        if (assetIdStr != null && !assetIdStr.isEmpty()) {
            try {
                int assetId = Integer.parseInt(assetIdStr);
                Asset asset = AssetDAO.getAssetById(assetId);
                
                if (asset != null) {
                    request.setAttribute("asset", asset);
                    request.getRequestDispatcher("updateAssetForm.jsp").forward(request, response);
                } else {
                    response.sendRedirect("ViewAssetServlet?error=Asset not found");
                }
            } catch (NumberFormatException e) {
                response.sendRedirect("ViewAssetServlet?error=Invalid asset ID");
            }
        } else {
            response.sendRedirect("ViewAssetServlet?error=Asset ID is required");
        }
    }
}