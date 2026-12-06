package com.example.customerservice.repositories;

import com.example.customerservice.entities.Customer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByEmail(@NotBlank(message = "Email is required") @Email(message = "Email format is invalid") String email);

    Optional<Customer> findByEmail(@NotBlank(message = "Email is required") @Email(message = "Email format is invalid") String email);
}
