package com.example.orderproject.service;

import com.example.orderproject.dto.OrderDTO;
import com.example.orderproject.mapper.OrderMapper;
import com.example.orderproject.model.Customer;
import com.example.orderproject.model.Notification;
import com.example.orderproject.model.Order;
import com.example.orderproject.model.OrderStatus;
import com.example.orderproject.repository.CustomerRepository;
import com.example.orderproject.repository.NotificationRepository;
import com.example.orderproject.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

//listare comenzi (pentru admin) + filtrare (folosind varianta 2 din repo)
//
//căutare comandă după ID (pentru client)
//
//update status (admin)
//
//cancel (doar dacă e PLASATA)
@Service
public class OrderService {
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final NotificationRepository notificationRepository;

    @Autowired
    public OrderService(CustomerRepository customerRepository, OrderRepository orderRepository, NotificationRepository notificationRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
        this.notificationRepository = notificationRepository;
    }

    public OrderDTO findOrderById(Long id){
        return orderRepository.findById(id).map(OrderMapper::orderToDTO).orElseThrow(() -> new RuntimeException("OrderNotFound"));
    }

    public List<OrderDTO> getAll(){
        return orderRepository.findAll().stream().map(OrderMapper::orderToDTO).toList();
    }

    public List<OrderDTO> filter(String email, String orderDateString, String orderStatusString) {
        List<Order> orders;

        LocalDate orderDate = null;
        OrderStatus orderStatus = null;

        if (orderDateString != null && !orderDateString.isBlank()) {
            orderDate = LocalDate.parse(orderDateString);
        }
        if (orderStatusString != null && !orderStatusString.isBlank()) {
             orderStatus = OrderStatus.valueOf(orderStatusString);
        }


        boolean hasEmail = email != null && !email.isBlank();
        boolean hasDate = orderDate != null;
        boolean hasOrderStatus = orderStatus != null;

        if (hasEmail && hasDate & hasOrderStatus) {
            Customer customer = customerRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Customer not found"));
            orders = orderRepository.findByCustomerAndOrderStatusAndOrderDate(customer, orderStatus, orderDate);
        } else if (hasEmail && !hasDate && !hasOrderStatus) {
            Customer customer = customerRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Customer not found"));
            orders = orderRepository.findByCustomer(customer);
        } else if (!hasEmail && !hasDate && hasOrderStatus) {
            orders = orderRepository.findByOrderStatus(orderStatus);
        } else if (!hasEmail && hasDate && !hasOrderStatus) {
            orders = orderRepository.findByOrderDate(orderDate);
        } else {
            orders = orderRepository.findAll();
        }

        return orders.stream().map(OrderMapper::orderToDTO).toList();
    }

    public void updateStatus(Long orderId, OrderDTO orderDTO){
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));

         OrderStatus oldOrderStatus = order.getOrderStatus();
         OrderStatus newOrderStatus = orderDTO.getOrderStatus();

        order.setOrderStatus(orderDTO.getOrderStatus());
        orderRepository.save(order);

        String message = "Order" + orderId +" Status Changed from " + oldOrderStatus + "to " + newOrderStatus;

        notificationRepository.save(
                new Notification(message,
                        order.getCustomer().getEmail(),
                        orderId,
                        LocalDate.now()
                ));
    }

    public void cancelOrder (Long orderId) throws Exception {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        if (order.getOrderStatus() == OrderStatus.PLASATA){
            orderRepository.delete(order);
        } else {
            throw new Exception("Order has already been processed.");
        }
    }

}
