package com.gicamube.payment_system.mapper;

import com.gicamube.payment_system.dto.PaymentRequest;
import com.gicamube.payment_system.dto.PaymentResponse;
import com.gicamube.payment_system.model.Payment;

public class PaymentMapper {

    public static Payment toEntity(PaymentRequest dto){
        Payment payment = new Payment();
        payment.setOrderId(dto.getOrderId());
        payment.setAmount(dto.getAmount());

        return payment;
    }

    public static PaymentResponse toResponse(Payment payment){
        return new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getCreatedAt()
        );
    }
}
