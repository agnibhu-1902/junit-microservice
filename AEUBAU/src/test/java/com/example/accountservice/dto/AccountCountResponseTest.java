package com.example.accountservice.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class AccountCountResponseTest {

    @Nested
    @DisplayName("Constructor and getter behavior")
    class ConstructorAndGetters {

        @Test
        @DisplayName("Should correctly set counts and total for typical positive values")
        void shouldCalculateTotalForPositiveValues() {
            // Arrange
            long visa = 10L;
            long mastercard = 15L;

            // Act
            AccountCountResponse response = new AccountCountResponse(visa, mastercard);

            // Assert
            assertThat(response.getVisaCount()).isEqualTo(visa);
            assertThat(response.getMastercardCount()).isEqualTo(mastercard);
            assertThat(response.getTotal()).isEqualTo(visa + mastercard);
        }

        @Test
        @DisplayName("Should handle zero counts")
        void shouldHandleZeroCounts() {
            // Arrange
            long visa = 0L;
            long mastercard = 0L;

            // Act
            AccountCountResponse response = new AccountCountResponse(visa, mastercard);

            // Assert
            assertThat(response.getVisaCount()).isZero();
            assertThat(response.getMastercardCount()).isZero();
            assertThat(response.getTotal()).isZero();
        }

        @Test
        @DisplayName("Should correctly calculate total when one count is zero")
        void shouldCalculateTotalWhenOneIsZero() {
            // Arrange
            long visa = 0L;
            long mastercard = 7L;

            // Act
            AccountCountResponse response = new AccountCountResponse(visa, mastercard);

            // Assert
            assertThat(response.getVisaCount()).isZero();
            assertThat(response.getMastercardCount()).isEqualTo(mastercard);
            assertThat(response.getTotal()).isEqualTo(mastercard);
        }

        @Test
        @DisplayName("Should correctly calculate total for large values")
        void shouldCalculateTotalForLargeValues() {
            // Arrange
            long visa = Long.MAX_VALUE / 2;
            long mastercard = Long.MAX_VALUE / 2;

            // Act
            AccountCountResponse response = new AccountCountResponse(visa, mastercard);

            // Assert
            assertThat(response.getVisaCount()).isEqualTo(visa);
            assertThat(response.getMastercardCount()).isEqualTo(mastercard);
            assertThat(response.getTotal()).isEqualTo(visa + mastercard);
        }

        @Test
        @DisplayName("Should allow negative counts (business rule not enforced here)")
        void shouldAllowNegativeCounts() {
            // Arrange
            long visa = -5L;
            long mastercard = -3L;

            // Act
            AccountCountResponse response = new AccountCountResponse(visa, mastercard);

            // Assert
            assertThat(response.getVisaCount()).isEqualTo(visa);
            assertThat(response.getMastercardCount()).isEqualTo(mastercard);
            assertThat(response.getTotal()).isEqualTo(visa + mastercard);
        }
    }
}