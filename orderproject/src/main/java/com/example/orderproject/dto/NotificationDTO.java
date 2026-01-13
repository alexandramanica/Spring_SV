package com.example.orderproject.dto;

import jakarta.persistence.Column;

import java.time.LocalDate;

public class NotificationDTO {
    private String message;

    private Long orderId;
    private LocalDate creationTime;

    public NotificationDTO() {
    }

    public NotificationDTO(String message, Long orderId, LocalDate creationTime) {
        this.message = message;
        this.orderId = orderId;
        this.creationTime = creationTime;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public LocalDate getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(LocalDate creationTime) {
        this.creationTime = creationTime;
    }
}
