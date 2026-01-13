package com.example.orderproject.dto;

import com.example.orderproject.model.Customer;
import com.example.orderproject.model.OrderStatus;

import java.time.LocalDate;

public class OrderDTO {
    private LocalDate orderDate;
    private OrderStatus orderStatus;
    private String customerName;
    private String customerEmail;

    public OrderDTO(){

    }

    public OrderDTO(LocalDate orderDate, OrderStatus orderStatus, String customerName, String customerEmail) {
        this.orderDate = orderDate;
        this.orderStatus = orderStatus;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
}
