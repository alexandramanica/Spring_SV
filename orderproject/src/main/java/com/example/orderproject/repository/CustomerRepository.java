package com.example.orderproject.repository;

import com.example.orderproject.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long > {
    //optional se pune cand te astepti la cel mult un rezulat
    //list se pune cand te astepti la mai multe

    Optional<Customer> findByEmail(String email);

}
