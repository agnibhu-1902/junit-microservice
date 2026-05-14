package com.example.accountservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Smoke test — verifies the Spring application context loads successfully.
 * Uses a test H2 in-memory database (configured in application.properties).
 */
@SpringBootTest(classes = AccountServiceApplication.class)
@ActiveProfiles("test")
class AccountServiceApplicationTest {

    @Test
    void contextLoads() {
        // Passes if the application context starts without errors
    }
}
