package com.asset.model;

public class Asset {
    private int asset_id;
    private String name;
    private String description;
    private double value;

    // ✅ Constructor
    public Asset(int asset_id, String name, String description, double value) {
        this.asset_id = asset_id;
        this.name = name;
        this.description = description;
        this.value = value;
    }

    // ✅ Getters and Setters
    public int getAsset_id() {
        return asset_id;
    }

    public void setAsset_id(int asset_id) {
        this.asset_id = asset_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }
}
