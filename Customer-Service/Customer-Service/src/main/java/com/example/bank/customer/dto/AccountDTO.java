package com.example.bank.customer.dto;

import lombok.Data;

@Data
public class AccountDTO {
    private Long id;
    private String type;
    private Double balance;
}
