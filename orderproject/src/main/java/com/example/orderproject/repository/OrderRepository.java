package com.example.orderproject.repository;

import com.example.orderproject.model.Customer;
import com.example.orderproject.model.Order;
import com.example.orderproject.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByOrderStatus(OrderStatus status);
    List<Order> findByOrderDate(LocalDate date);
    List<Order> findByCustomer(Customer customer);

    List<Order> findByCustomerAndOrderStatusAndOrderDate(
            Customer customer,
            OrderStatus orderStatus,
            LocalDate date
    );

}