package com.asset.servlet;

import java.io.IOException;
import java.util.List; // Add this import
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.asset.model.Asset; // Also add this import
import com.asset.dao.AssetDAO; // And this import

@WebServlet("/ViewAssetServlet")
public class ViewAssetServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Asset> assetList = AssetDAO.getAllAssets();
        
        // Add debugging
        System.out.println("Asset List Size: " + assetList.size());
        if (!assetList.isEmpty()) {
            System.out.println("First asset: " + assetList.get(0).getName());
        }
        
        request.setAttribute("assetList", assetList);
        request.getRequestDispatcher("viewAsset.jsp").forward(request, response);
    }
}