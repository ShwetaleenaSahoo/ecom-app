package com.backend.ecom_backend.model.dto;

public record OrderItemResponse(String productName, int quantity, int totalPrice) {
}
