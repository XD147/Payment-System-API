package com.gicamube.payment_system.controller;

import com.gicamube.payment_system.dto.*;
import com.gicamube.payment_system.mapper.PaymentMapper;
import com.gicamube.payment_system.model.Payment;
import com.gicamube.payment_system.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@Tag(name = "Payments", description = "API administración de pagos")
public class PaymentController {

    private final PaymentService service;

    @Operation(summary = "Obtener todos los pagos")
    @GetMapping
    public List<PaymentResponse> getAll(){
        return service.getAll();
    }

    @Operation(summary = "Crear nuevo pago")
    @PostMapping
    public PaymentResponse create(@Valid @RequestBody PaymentRequest request){
        Payment payment = service.createPayment(request.getOrderId(), request.getAmount());

        return PaymentMapper.toResponse(payment);
    }

    @Operation(summary = "Confirmar pago")
    @PostMapping("/{id}/confirm")
    public PaymentResponse confirm(@PathVariable Long id){
        Payment payment = service.confirmPayment(id);

        return PaymentMapper.toResponse(payment);
    }

    @Operation(summary = "Obtener pago")
    @GetMapping("/{id}")
    public PaymentResponse getPay(@PathVariable Long id)
    {
        Payment payment = service.getPayment(id);

        return PaymentMapper.toResponse(payment);
    }

    @Operation(summary = "Eliminar pago")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
