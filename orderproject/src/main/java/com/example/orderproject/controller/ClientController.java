package com.example.orderproject.controller;

import com.example.orderproject.dto.NotificationDTO;
import com.example.orderproject.dto.OrderDTO;
import com.example.orderproject.service.NotificationService;
import com.example.orderproject.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client")
public class ClientController {
    private OrderService orderService;
    private NotificationService notificationService;

    public ClientController(OrderService orderService, NotificationService notificationService) {

        this.orderService = orderService;
        this.notificationService = notificationService;
    }

    @GetMapping("/all-orders")
    public  List<OrderDTO> getAllOrders(){
        return orderService.getAll();
    }
    @GetMapping("/order/{orderId}")
    public OrderDTO getOrder(@PathVariable(required = true) Long orderId){
        return orderService.findOrderById(orderId);
    }
    @GetMapping("/filter-orders")
    public List<OrderDTO> filterOrder(
                                      @RequestParam (required = false) String email,
                                      @RequestParam (required = false) String orderDate,
                                      @RequestParam (required = false) String orderStatus){
        return orderService.filter(email, orderDate, orderStatus);
    }

    @GetMapping("/notifications")
    public List<NotificationDTO> getNotification(@RequestParam (required = true) String customerEmail){
        return notificationService.getNotification(customerEmail);
    }

}
