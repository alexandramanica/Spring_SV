package com.example.orderproject.util;

import com.example.orderproject.model.Customer;
import com.example.orderproject.model.Order;
import com.example.orderproject.model.OrderStatus;
import com.example.orderproject.repository.CustomerRepository;
import com.example.orderproject.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.*;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {
    private CustomerRepository customerRepository;
    private OrderRepository orderRepository;

    public DataLoader(CustomerRepository customerRepository, OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
    }

    public void loadCustomerData() {
        if (customerRepository.count() > 0) return;
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        new ClassPathResource("data/customers.txt").getInputStream()
                ))) {

            String linie;

            while ((linie = br.readLine()) != null) {
                if (linie.isBlank()) continue;
                String[] parts = linie.split(";");
                String nume = parts[0].trim();
                String email = parts[1].trim();

                customerRepository.save(new Customer(nume, email));


            }
        } catch (FileNotFoundException ex) {
            throw new RuntimeException(ex);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

        public void loadOrderData() throws IOException {
        if (orderRepository.count()>0) return;
        try(BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        new ClassPathResource("data/orders.txt").getInputStream(), StandardCharsets.UTF_8
                ))){
            String linie;
            while((linie = br.readLine()) != null){
                String[] parts = linie.split(";");
                LocalDate orderDate = LocalDate.parse(parts[0].trim());
                OrderStatus orderStatus = OrderStatus.valueOf(parts[1].trim());
                String customerEmail = parts[2].trim();

                Customer customerEntity = customerRepository.findByEmail(customerEmail).orElseThrow();

                orderRepository.save(new Order(orderDate , orderStatus, customerEntity));

            }

        }

    }

    @Override
    public void run(String... args) throws Exception {
        loadCustomerData();
        loadOrderData();
    }



}
