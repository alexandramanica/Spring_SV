package com.example.orderproject.mapper;

import com.example.orderproject.dto.OrderDTO;
import com.example.orderproject.model.Order;

public class OrderMapper {
    public OrderMapper() {
    }

    public static OrderDTO orderToDTO(Order order){
        return new OrderDTO(
                order.getOrderDate(),
                order.getOrderStatus(),
                order.getCustomer().getName(),
                order.getCustomer().getEmail()
        );
    }

}
