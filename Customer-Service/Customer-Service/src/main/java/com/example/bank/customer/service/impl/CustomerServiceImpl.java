package com.example.bank.customer.service.impl;

import com.example.bank.customer.client.AccountClient;
import com.example.bank.customer.dto.CustomerRequest;
import com.example.bank.customer.dto.CustomerResponse;
import com.example.bank.customer.entity.Customer;
import com.example.bank.customer.exception.CustomerNotFoundException;
import com.example.bank.customer.repository.CustomerRepository;
import com.example.bank.customer.service.CustomerService;
import com.example.bank.customer.util.MapperUtil;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final AccountClient accountClient;

    @Override
    public CustomerResponse create(CustomerRequest request) {
        Customer customer = repository.save(MapperUtil.toEntity(request));
        return MapperUtil.toResponse(customer, null);
    }

    @Override
    @Cacheable(value = "customer", key = "#id")
    public CustomerResponse getById(Long id) {

        Customer customer = repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        return MapperUtil.toResponse(
                customer,
                accountClient.getAccounts(id)
        );
    }
}
