package com.example.accountservice.service;

import com.example.accountservice.dto.AccountCountResponse;
import com.example.accountservice.model.AccountType;
import com.example.accountservice.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountCountResponse countByType() {
        long visaCount = accountRepository.countByAccountType(AccountType.VISA);
        long mastercardCount = accountRepository.countByAccountType(AccountType.MASTERCARD);
        return new AccountCountResponse(visaCount, mastercardCount);
    }
}
