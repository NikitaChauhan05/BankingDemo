package com.example.bank.customer.service;


import com.example.bank.customer.dto.CustomerRequest;
import com.example.bank.customer.dto.CustomerResponse;

public interface CustomerService {

    CustomerResponse create(CustomerRequest request);

    CustomerResponse getById(Long id);
}
