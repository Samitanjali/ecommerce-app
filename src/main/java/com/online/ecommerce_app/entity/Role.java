package com.online.ecommerce_app.entity;

public enum Role {
    CUSTOMER("Customer", "The user has role customer"),
    ADMIN("Admin", "The user has role Admin");

    private final String role;
    private final String description;

    Role(String role, String description) {
        this.role = role;
        this.description = description;
    }
}
