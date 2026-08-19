package com.online.ecommerce_app.entity;

import java.util.Optional;

public enum Status {
    PLACED("Placed", "The order has been received"),
    DELIVERED("Delivered", "The order has successfully reached to the customer"),
    CANCELLED("Cancelled", "The order was cancelled");

    private final String displayName;
    private final String description;

    Status(String displayName, String description) {
        if(displayName == null || displayName.isBlank()) {
            throw new IllegalArgumentException("Display name can not be empty.");
        }
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public static Optional<Status> fromString(String statusStr) {
        if(statusStr == null) return Optional.empty();
        try {
            return Optional.of(Status.valueOf(statusStr.toUpperCase().trim()));
        } catch (IllegalArgumentException iae) {
            return Optional.empty();
        }
    }
}
