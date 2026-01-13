package com.example.orderproject.controller;

import com.example.orderproject.dto.OrderDTO;
import com.example.orderproject.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;


@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final OrderService orderService;

    public AdminController(OrderService orderService) {
        this.orderService = orderService;
    }
    @DeleteMapping("/cancel-order/{orderId}")
    public ResponseEntity<String> cancelOrder(@PathVariable (required = true )Long orderId) throws Exception {
        orderService.cancelOrder(orderId);
        return ResponseEntity.ok("Order Canceled. Order no. " + orderId);
    }

    @PostMapping("/update-status/{orderId}")
    public ResponseEntity<String> modifyStatus(@PathVariable (required = true )Long orderId,
                             @RequestBody (required = true)OrderDTO orderDTO){
        orderService.updateStatus(orderId, orderDTO);
        return ResponseEntity.ok("Order Status Updated. Order no. " + orderId);
    }
}
