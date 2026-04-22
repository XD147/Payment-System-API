package com.gicamube.payment_system.dto;

import com.gicamube.payment_system.model.PaymentStatus;
import java.time.LocalDateTime;

public record PaymentResponse(
        Long id,
        Long orderId,
        Double amount,
        PaymentStatus status,
        LocalDateTime createdAt
) {
}
