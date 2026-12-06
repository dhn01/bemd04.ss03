package com.example.customerservice.controllers;

import com.example.customerservice.dto.req.CustomerLoginDTO;
import com.example.customerservice.dto.req.CustomerRequestDTO;
import com.example.customerservice.dto.res.CustomerResponseDTO;
import com.example.customerservice.services.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<CustomerResponseDTO> register(
            @Valid @RequestBody CustomerRequestDTO request) {

        CustomerResponseDTO response =
                customerService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> getById(
            @PathVariable Long id) {

        CustomerResponseDTO response =
                customerService.getById(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/login")
    public ResponseEntity<CustomerResponseDTO> login(
            @Valid @RequestBody CustomerLoginDTO request) {

        CustomerResponseDTO response =
                customerService.login(request);

        return ResponseEntity.ok(response);
    }
}
