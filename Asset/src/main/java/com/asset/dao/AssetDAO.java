package com.asset.dao;

import java.sql.*;
import java.util.*;
import com.asset.model.Asset;

public class AssetDAO {

    public static int addAsset(Asset asset) {
        int status = 0;
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO Asset(name, description, value) VALUES (?, ?, ?)");
            ps.setString(1, asset.getName());
            ps.setString(2, asset.getDescription());
            ps.setDouble(3, asset.getValue());
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    public static List<Asset> getAllAssets() {
        List<Asset> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Asset");
            while (rs.next()) {
                Asset asset = new Asset(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4));
                list.add(asset);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static int updateAsset(Asset asset) {
        int status = 0;
        try {
            Connection conn = DBConnection.getConnection();

            // ✅ Check if connection is established
            if (conn == null) {
                System.err.println("DB connection is NULL. Check DB configuration.");
                return status;
            }

            String sql = "UPDATE Asset SET name=?, description=?, value=? WHERE asset_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            // ✅ Debug - Print input values
            System.out.println("Updating Asset...");
            System.out.println("Asset ID: " + asset.getAsset_id());
            System.out.println("Name: " + asset.getName());
            System.out.println("Description: " + asset.getDescription());
            System.out.println("Value: " + asset.getValue());

            ps.setString(1, asset.getName());
            ps.setString(2, asset.getDescription());
            ps.setDouble(3, asset.getValue());
            ps.setInt(4, asset.getAsset_id());

            // ✅ Execute update and check status
            status = ps.executeUpdate();
            System.out.println("Update Status: " + status);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error while updating asset: " + e.getMessage());
        }
        return status;
    }

    public static int deleteAsset(int asset_id) {
        int status = 0;
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM Asset WHERE asset_id=?");
            ps.setInt(1, asset_id);
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

	
    public static boolean addAsset(String name, String description, double value) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO Asset(name, description, value) VALUES (?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setDouble(3, value);
            int status = ps.executeUpdate();
            return status > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        
    }
    public static Asset getAssetById(int assetId) {
        Asset asset = null;
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM Asset WHERE asset_id=?");
            ps.setInt(1, assetId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                asset = new Asset(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return asset;
    }
}
	
