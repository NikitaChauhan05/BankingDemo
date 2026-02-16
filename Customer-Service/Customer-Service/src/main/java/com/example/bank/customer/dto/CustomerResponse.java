package com.example.bank.customer.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
    private String mobile;
    private List<AccountDTO> accounts;
}
