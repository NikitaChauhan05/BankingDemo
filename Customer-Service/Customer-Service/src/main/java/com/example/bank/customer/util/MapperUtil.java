package com.example.bank.customer.util;

import com.example.bank.customer.dto.CustomerRequest;
import com.example.bank.customer.dto.CustomerResponse;
import com.example.bank.customer.entity.Customer;

import java.util.List;

public class MapperUtil {

    public static Customer toEntity(CustomerRequest request) {
        return Customer.builder()
                .name(request.getName())
                .email(request.getEmail())
                .mobile(request.getMobile())
                .build();
    }

    public static CustomerResponse toResponse(Customer customer, List<?> accounts) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .mobile(customer.getMobile())
                .accounts((List) accounts)
                .build();
    }
}
