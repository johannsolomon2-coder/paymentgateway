package com.johann.paymentgateway.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(
        Long id,
        String merchantId,
        BigDecimal amount,
        String currency,
        String status,
        LocalDateTime createdAt
) {}