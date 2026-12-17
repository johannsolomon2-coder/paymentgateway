package com.johann.paymentgateway.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PaymentRequest(
        @NotBlank String merchantId,
        @NotBlank String idempotencyKey,
        @NotNull @DecimalMin("1.0") BigDecimal amount,
        @NotBlank String currency,
        @NotBlank String paymentMethod
) {}