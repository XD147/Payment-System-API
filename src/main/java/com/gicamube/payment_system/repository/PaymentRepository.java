package com.gicamube.payment_system.repository;

import com.gicamube.payment_system.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
