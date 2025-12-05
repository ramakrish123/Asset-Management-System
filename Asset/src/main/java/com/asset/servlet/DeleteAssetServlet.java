package com.asset.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.asset.dao.AssetDAO;

@WebServlet("/DeleteAssetServlet")
public class DeleteAssetServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String assetIdStr = request.getParameter("asset_id");
        
        if (assetIdStr != null && !assetIdStr.isEmpty()) {
            try {
                int assetId = Integer.parseInt(assetIdStr);
                int status = AssetDAO.deleteAsset(assetId);
                
                if (status > 0) {
                    response.sendRedirect("ViewAssetServlet?success=Asset deleted successfully");
                } else {
                    response.sendRedirect("ViewAssetServlet?error=Failed to delete asset");
                }
            } catch (NumberFormatException e) {
                response.sendRedirect("ViewAssetServlet?error=Invalid asset ID");
            }
        } else {
            response.sendRedirect("ViewAssetServlet?error=Asset ID is required");
        }
    }
}
