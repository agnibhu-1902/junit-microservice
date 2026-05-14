package com.example.accountservice.service;

import com.example.accountservice.dto.AccountCountResponse;
import com.example.accountservice.model.AccountType;
import com.example.accountservice.repository.AccountRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pure unit test — no Spring context, uses a simple mock for AccountRepository.
 * Avoids Mockito inline-mock issues on Java 25 by using interface-based mocking
 * via MockitoExtension (subclass mocking, not inline).
 */
@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    @DisplayName("countByType returns correct counts for both types")
    void countByType_returnsCorrectCounts() {
        when(accountRepository.countByAccountType(AccountType.VISA)).thenReturn(5L);
        when(accountRepository.countByAccountType(AccountType.MASTERCARD)).thenReturn(3L);

        AccountCountResponse result = accountService.countByType();

        assertThat(result.getVisaCount()).isEqualTo(5L);
        assertThat(result.getMastercardCount()).isEqualTo(3L);
        assertThat(result.getTotal()).isEqualTo(8L);
        verify(accountRepository).countByAccountType(AccountType.VISA);
        verify(accountRepository).countByAccountType(AccountType.MASTERCARD);
    }

    @Test
    @DisplayName("countByType returns zero counts when repository returns 0")
    void countByType_returnsZeroWhenEmpty() {
        when(accountRepository.countByAccountType(AccountType.VISA)).thenReturn(0L);
        when(accountRepository.countByAccountType(AccountType.MASTERCARD)).thenReturn(0L);

        AccountCountResponse result = accountService.countByType();

        assertThat(result.getVisaCount()).isZero();
        assertThat(result.getMastercardCount()).isZero();
        assertThat(result.getTotal()).isZero();
    }

    @Test
    @DisplayName("countByType propagates exception from repository")
    void countByType_propagatesException() {
        RuntimeException ex = new RuntimeException("DB error");
        when(accountRepository.countByAccountType(AccountType.VISA)).thenThrow(ex);

        assertThatThrownBy(() -> accountService.countByType()).isSameAs(ex);
        verify(accountRepository).countByAccountType(AccountType.VISA);
        verifyNoMoreInteractions(accountRepository);
    }

    @Test
    @DisplayName("countByType returns only VISA count when MASTERCARD is zero")
    void countByType_onlyVisa() {
        when(accountRepository.countByAccountType(AccountType.VISA)).thenReturn(7L);
        when(accountRepository.countByAccountType(AccountType.MASTERCARD)).thenReturn(0L);

        AccountCountResponse result = accountService.countByType();

        assertThat(result.getVisaCount()).isEqualTo(7L);
        assertThat(result.getMastercardCount()).isZero();
        assertThat(result.getTotal()).isEqualTo(7L);
    }
}
