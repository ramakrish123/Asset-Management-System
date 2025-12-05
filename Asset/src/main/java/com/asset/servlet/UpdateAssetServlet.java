package com.asset.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.asset.dao.AssetDAO;
import com.asset.model.Asset;

@WebServlet("/UpdateAssetServlet")
public class UpdateAssetServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	String assetIdStr = request.getParameter("asset_id");
    	String name = request.getParameter("name");
    	String description = request.getParameter("description");
    	String valueStr = request.getParameter("value");

    	// ✅ Check if parameters are received
    	System.out.println("Received Parameters:");
    	System.out.println("Asset ID: " + assetIdStr);
    	System.out.println("Name: " + name);
    	System.out.println("Description: " + description);
    	System.out.println("Value: " + valueStr);

    	try {
    	    int assetId = Integer.parseInt(assetIdStr);
    	    double value = Double.parseDouble(valueStr);

    	    Asset asset = new Asset(assetId, name, description, value);
    	    int status = AssetDAO.updateAsset(asset);

    	    if (status > 0) {
    	        response.sendRedirect("ViewAssetServlet?success=Asset updated successfully");
    	    } else {
    	    	response.sendRedirect("updateAssetForm.jsp?error=Failed to update asset&asset_id=" + assetId);    	    }
    	} catch (NumberFormatException e) {
    	    e.printStackTrace();
    	    response.sendRedirect("ViewAssetServlet?error=Invalid input data");
    	}

    }
}
