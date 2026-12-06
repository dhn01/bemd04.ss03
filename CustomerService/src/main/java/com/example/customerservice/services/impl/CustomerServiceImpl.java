package com.example.customerservice.services.impl;

import com.example.customerservice.dto.req.CustomerLoginDTO;
import com.example.customerservice.dto.req.CustomerRequestDTO;
import com.example.customerservice.dto.res.CustomerResponseDTO;
import com.example.customerservice.entities.Customer;
import com.example.customerservice.exceptions.EmailAlreadyExistsException;
import com.example.customerservice.exceptions.ResourceNotFoundException;
import com.example.customerservice.repositories.CustomerRepository;
import com.example.customerservice.services.CustomerService;

import com.example.customerservice.utils.mappers.CustomerMapper;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponseDTO register(CustomerRequestDTO request) {
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "Email already exists"
            );
        }

        Customer customer = Customer.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();

        Customer savedCustomer = customerRepository.save(customer);

        return customerMapper.toCustomerResponseDTO(savedCustomer);
    }

    @Override
    public CustomerResponseDTO getById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with id: " + id
                        )
                );

        return customerMapper.toCustomerResponseDTO(customer);
    }

    @Override
    public CustomerResponseDTO login(CustomerLoginDTO request) {

        Customer customer = customerRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "email or password incorrect"
                        )
                );

        if (customer.getPassword().equals(request.getPassword())) {
            return customerMapper.toCustomerResponseDTO(customer);
        }

        throw new ResourceNotFoundException("Email or password incorrect");
    }
}
