package com.gicamube.payment_system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PaymentRequest {

    @NotNull
    @Schema(example = "1")
    private Long orderId;

    @NotNull
    @Positive
    @Schema(example = "100.0")
    private Double amount;
}
