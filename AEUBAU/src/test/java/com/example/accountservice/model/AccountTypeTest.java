package com.example.accountservice.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class AccountTypeTest {

    @Nested
    @DisplayName("Enum constants verification")
    class EnumConstants {

        @Test
        @DisplayName("Should contain VISA and MASTERCARD")
        void shouldContainAllDefinedConstants() {
            AccountType[] values = AccountType.values();

            assertThat(values)
                    .containsExactly(AccountType.VISA, AccountType.MASTERCARD);
        }

        @Test
        @DisplayName("VISA should have correct name and ordinal")
        void visaProperties() {
            assertThat(AccountType.VISA.name()).isEqualTo("VISA");
            assertThat(AccountType.VISA.ordinal()).isZero();
        }

        @Test
        @DisplayName("MASTERCARD should have correct name and ordinal")
        void mastercardProperties() {
            assertThat(AccountType.MASTERCARD.name()).isEqualTo("MASTERCARD");
            assertThat(AccountType.MASTERCARD.ordinal()).isEqualTo(1);
        }
    }

    @Nested
    @DisplayName("valueOf behavior")
    class ValueOfTests {

        @Test
        @DisplayName("valueOf should return correct enum constant for valid name")
        void valueOfValid() {
            assertThat(AccountType.valueOf("VISA")).isSameAs(AccountType.VISA);
            assertThat(AccountType.valueOf("MASTERCARD")).isSameAs(AccountType.MASTERCARD);
        }

        @Test
        @DisplayName("valueOf should throw IllegalArgumentException for invalid name")
        void valueOfInvalid() {
            assertThatThrownBy(() -> AccountType.valueOf("AMEX"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("No enum constant");
        }

        @Test
        @DisplayName("valueOf should be case-sensitive")
        void valueOfCaseSensitivity() {
            assertThatThrownBy(() -> AccountType.valueOf("visa"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}