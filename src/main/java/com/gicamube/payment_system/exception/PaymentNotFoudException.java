package com.gicamube.payment_system.exception;

public class PaymentNotFoudException extends RuntimeException{
    public PaymentNotFoudException(String message) {
        super(message);
    }
}
