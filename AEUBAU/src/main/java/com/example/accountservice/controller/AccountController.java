package com.example.accountservice.controller;

import com.example.accountservice.dto.AccountCountResponse;
import com.example.accountservice.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * GET /api/accounts/count
     * Returns the count of Visa and Mastercard accounts.
     */
    @GetMapping("/count")
    public ResponseEntity<AccountCountResponse> getAccountCounts() {
        return ResponseEntity.ok(accountService.countByType());
    }
}
