package com.example.customerservice.services;

import com.example.customerservice.dto.req.CustomerLoginDTO;
import com.example.customerservice.dto.req.CustomerRequestDTO;
import com.example.customerservice.dto.res.CustomerResponseDTO;

public interface CustomerService {

    CustomerResponseDTO register(CustomerRequestDTO request);

    CustomerResponseDTO getById(Long id);

    CustomerResponseDTO login(CustomerLoginDTO request);
}
