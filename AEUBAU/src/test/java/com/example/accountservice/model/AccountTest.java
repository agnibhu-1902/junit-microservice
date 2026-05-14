package com.example.accountservice.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AccountTest {

    @Nested
    @DisplayName("Constructor and getters")
    class ConstructorAndGetters {

        @Test
        @DisplayName("No-arg constructor should create an Account with null fields")
        void noArgConstructor() {
            Account account = new Account();
            assertThat(account.getId()).isNull();
            assertThat(account.getAccountNumber()).isNull();
            assertThat(account.getAccountType()).isNull();
            assertThat(account.getStatus()).isNull();
        }

        @Test
        @DisplayName("All-arg constructor should set all fields correctly")
        void allArgConstructor() {
            Account account = new Account("4111-1111-1111-1111", AccountType.VISA, AccountStatus.OPEN);
            assertThat(account.getAccountNumber()).isEqualTo("4111-1111-1111-1111");
            assertThat(account.getAccountType()).isEqualTo(AccountType.VISA);
            assertThat(account.getStatus()).isEqualTo(AccountStatus.OPEN);
        }

        @Test
        @DisplayName("Setters should update fields correctly")
        void setters() {
            Account account = new Account();
            account.setId(42L);
            account.setAccountNumber("5111-1111-1111-1111");
            account.setAccountType(AccountType.MASTERCARD);
            account.setStatus(AccountStatus.CLOSED);

            assertThat(account.getId()).isEqualTo(42L);
            assertThat(account.getAccountNumber()).isEqualTo("5111-1111-1111-1111");
            assertThat(account.getAccountType()).isEqualTo(AccountType.MASTERCARD);
            assertThat(account.getStatus()).isEqualTo(AccountStatus.CLOSED);
        }
    }

    @Nested
    @DisplayName("AccountType enum")
    class AccountTypeTests {

        @Test
        @DisplayName("Should contain VISA and MASTERCARD")
        void shouldContainExpectedValues() {
            assertThat(AccountType.values())
                    .containsExactly(AccountType.VISA, AccountType.MASTERCARD);
        }
    }

    @Nested
    @DisplayName("AccountStatus enum")
    class AccountStatusTests {

        @Test
        @DisplayName("Should contain OPEN and CLOSED")
        void shouldContainExpectedValues() {
            assertThat(AccountStatus.values())
                    .containsExactly(AccountStatus.OPEN, AccountStatus.CLOSED);
        }
    }
}
