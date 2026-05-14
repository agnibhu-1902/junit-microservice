package com.example.accountservice.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class AccountStatusTest {

    @Nested
    @DisplayName("Enum constants verification")
    class Constants {

        @Test
        @DisplayName("Should contain exactly OPEN and CLOSED")
        void shouldContainAllDefinedConstants() {
            AccountStatus[] values = AccountStatus.values();
            assertThat(values)
                    .containsExactly(AccountStatus.OPEN, AccountStatus.CLOSED);
        }

        @Test
        @DisplayName("OPEN constant should have correct name")
        void openConstantName() {
            assertThat(AccountStatus.OPEN.name()).isEqualTo("OPEN");
        }

        @Test
        @DisplayName("CLOSED constant should have correct name")
        void closedConstantName() {
            assertThat(AccountStatus.CLOSED.name()).isEqualTo("CLOSED");
        }
    }

    @Nested
    @DisplayName("valueOf behavior")
    class ValueOfTests {

        @Test
        @DisplayName("valueOf should return correct enum for valid name")
        void valueOfValidName() {
            assertThat(AccountStatus.valueOf("OPEN")).isSameAs(AccountStatus.OPEN);
            assertThat(AccountStatus.valueOf("CLOSED")).isSameAs(AccountStatus.CLOSED);
        }

        @Test
        @DisplayName("valueOf should be case‑sensitive")
        void valueOfCaseSensitive() {
            assertThatThrownBy(() -> AccountStatus.valueOf("open"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("No enum constant");
        }

        @Test
        @DisplayName("valueOf should throw IllegalArgumentException for unknown name")
        void valueOfUnknownName() {
            assertThatThrownBy(() -> AccountStatus.valueOf("UNKNOWN"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("No enum constant");
        }

        @Test
        @DisplayName("valueOf should throw NullPointerException for null argument")
        void valueOfNullArgument() {
            assertThatNullPointerException()
                    .isThrownBy(() -> AccountStatus.valueOf(null));
        }
    }

    @Nested
    @DisplayName("Enum ordinal verification")
    class OrdinalTests {

        @Test
        @DisplayName("OPEN should have ordinal 0")
        void openOrdinal() {
            assertThat(AccountStatus.OPEN.ordinal()).isZero();
        }

        @Test
        @DisplayName("CLOSED should have ordinal 1")
        void closedOrdinal() {
            assertThat(AccountStatus.CLOSED.ordinal()).isOne();
        }
    }
}