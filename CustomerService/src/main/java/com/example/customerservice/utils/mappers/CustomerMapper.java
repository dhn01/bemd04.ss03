package com.example.customerservice.utils.mappers;

import com.example.customerservice.dto.req.CustomerRequestDTO;
import com.example.customerservice.dto.res.CustomerResponseDTO;
import com.example.customerservice.entities.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerResponseDTO toCustomerResponseDTO(Customer customer);
    Customer toCustomer(CustomerRequestDTO customerRequestDTO);

}
