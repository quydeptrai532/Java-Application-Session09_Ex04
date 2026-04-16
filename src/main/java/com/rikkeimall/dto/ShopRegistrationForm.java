package com.rikkeimall.dto;

public class ShopRegistrationForm {
    // Thuộc tính Bước 1
    private String fullName;
    private String phoneNumber;

    // Thuộc tính Bước 2
    private String shopName;
    private String shopAddress;

    public ShopRegistrationForm(String fullName, String phoneNumber, String shopName, String shopAddress) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.shopName = shopName;
        this.shopAddress = shopAddress;
    }

    public ShopRegistrationForm() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getShopAddress() {
        return shopAddress;
    }

    public void setShopAddress(String shopAddress) {
        this.shopAddress = shopAddress;
    }
}