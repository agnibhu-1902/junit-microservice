package com.example.accountservice.controller;

import com.example.accountservice.dto.AccountCountResponse;
import com.example.accountservice.service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pure unit test — no Spring context, no Mockito inline mocking issues.
 */
@ExtendWith(MockitoExtension.class)
class AccountControllerTest {

    @Mock
    private AccountService accountService;

    @InjectMocks
    private AccountController accountController;

    @Test
    @DisplayName("getAccountCounts returns 200 OK with service response")
    void getAccountCounts_returnsOkWithBody() {
        AccountCountResponse expected = new AccountCountResponse(5L, 3L);
        when(accountService.countByType()).thenReturn(expected);

        ResponseEntity<AccountCountResponse> response = accountController.getAccountCounts();

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isSameAs(expected);
        verify(accountService, times(1)).countByType();
    }

    @Test
    @DisplayName("getAccountCounts returns 200 OK with zero counts")
    void getAccountCounts_returnsZeroCounts() {
        when(accountService.countByType()).thenReturn(new AccountCountResponse(0L, 0L));

        ResponseEntity<AccountCountResponse> response = accountController.getAccountCounts();

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getVisaCount()).isZero();
        assertThat(response.getBody().getMastercardCount()).isZero();
        assertThat(response.getBody().getTotal()).isZero();
    }

    @Test
    @DisplayName("getAccountCounts propagates exception from service")
    void getAccountCounts_propagatesException() {
        RuntimeException ex = new RuntimeException("DB error");
        when(accountService.countByType()).thenThrow(ex);

        assertThatThrownBy(() -> accountController.getAccountCounts())
                .isSameAs(ex);
        verify(accountService, times(1)).countByType();
    }
}
