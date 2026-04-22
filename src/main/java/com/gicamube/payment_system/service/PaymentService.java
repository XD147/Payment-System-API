package com.gicamube.payment_system.service;


import com.gicamube.payment_system.dto.PaymentResponse;
import com.gicamube.payment_system.exception.PaymentAlreadyPucessedException;
import com.gicamube.payment_system.exception.PaymentNotFoudException;
import com.gicamube.payment_system.mapper.PaymentMapper;
import com.gicamube.payment_system.model.Payment;
import com.gicamube.payment_system.model.PaymentStatus;
import com.gicamube.payment_system.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repository;

    public List<PaymentResponse> getAll(){
        return repository.findAll()
                .stream()
                .map(PaymentMapper::toResponse)
                .toList();
    }

    // 🥇 Crear pago
    public Payment createPayment(Long orderId, Double amount) {

        Payment payment = new Payment();

        payment.setOrderId(orderId);
        payment.setAmount(amount);
        payment.setStatus(PaymentStatus.PENDING);
        payment.setCreatedAt(LocalDateTime.now());

        return repository.save(payment);
    }

    ///  Confirmar pago
    public Payment confirmPayment(Long id) {

        Payment payment = repository.findById(id)
                .orElseThrow(() -> new PaymentNotFoudException("Pago no encontrado"));

        ///  regla crítica
        if (payment.getStatus() != PaymentStatus.PENDING) {
            throw new PaymentAlreadyPucessedException("Pago procesado");
        }

        ///  simulación de pago externo
        boolean success = new Random().nextBoolean();

        payment.setStatus(success ? PaymentStatus.PAID : PaymentStatus.FAILED);

        return repository.save(payment);
    }

    /// Obtener pago
    public Payment getPayment(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PaymentNotFoudException("Pago no encontrado"));
    }

    public void delete(Long id){
        Payment payment = getPayment(id);

        repository.delete(payment);
    }
}
