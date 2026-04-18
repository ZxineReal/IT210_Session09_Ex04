package org.example.session09_ex04.model;

import java.io.Serializable;

public class SellerRegistrationForm implements Serializable {
    private String fullName;
    private String phone;
    private String email;
    private String idCard;
    private String shopName;
    private String shopAddress;
    private String description;
    private String businessType;

    public SellerRegistrationForm() {
    }

    public SellerRegistrationForm(String fullName, String phone, String email, String idCard, String shopName, String shopAddress, String description, String businessType) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.idCard = idCard;
        this.shopName = shopName;
        this.shopAddress = shopAddress;
        this.description = description;
        this.businessType = businessType;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }
}