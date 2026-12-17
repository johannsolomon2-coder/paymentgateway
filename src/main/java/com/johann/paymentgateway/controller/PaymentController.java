package com.johann.paymentgateway.controller;

import com.johann.paymentgateway.dto.PaymentRequest;
import com.johann.paymentgateway.dto.PaymentResponse;
import com.johann.paymentgateway.entity.Payment;
import com.johann.paymentgateway.entity.PaymentStatus;
import com.johann.paymentgateway.repository.PaymentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Random;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;
    private final Random random = new Random();

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody PaymentRequest request) {

        // Same key sent again? Return the old payment, don't create a new one
        var existing = paymentRepository.findByIdempotencyKey(request.idempotencyKey());
        if (existing.isPresent()) {
            return ResponseEntity.ok(mapToResponse(existing.get()));
        }

        Payment payment = Payment.builder()
                .merchantId(request.merchantId())
                .idempotencyKey(request.idempotencyKey())
                .amount(request.amount())
                .currency(request.currency())
                .paymentMethod(request.paymentMethod())
                .build();

        // Pretend to process the payment
        payment.setStatus(random.nextBoolean() ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        payment.setUpdatedAt(LocalDateTime.now());

        Payment saved = paymentRepository.save(payment);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapToResponse(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPayment(@PathVariable Long id) {
        return paymentRepository.findById(id)
                .map(p -> ResponseEntity.ok(mapToResponse(p)))
                .orElse(ResponseEntity.notFound().build());
    }

    private PaymentResponse mapToResponse(Payment p) {
        return new PaymentResponse(
                p.getId(), p.getMerchantId(), p.getAmount(),
                p.getCurrency(), p.getStatus().name(), p.getCreatedAt()
        );
    }
}