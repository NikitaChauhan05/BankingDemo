package com.example.bank.customer.client;


import com.example.bank.customer.dto.AccountDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "account-service", url = "${account.service.url}")
public interface AccountClient {

    @GetMapping("/accounts/customer/{customerId}")
    List<AccountDTO> getAccounts(@PathVariable Long customerId);
}
