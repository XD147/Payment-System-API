package com.gicamube.payment_system.exception;

public class PaymentAlreadyPucessedException extends RuntimeException{
    public PaymentAlreadyPucessedException(String message) {
        super(message);
    }
}
