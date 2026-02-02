package com.kolla.payment.paymentcrud;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {

    private List<Payment> payments = new ArrayList<>();
    private AtomicLong idCounter = new AtomicLong();

    // CREATE
    public Payment createPayment(Payment payment) {
        payment.setPaymentId(idCounter.incrementAndGet());
        payment.setPaymentDate(LocalDateTime.now());
        payments.add(payment);
        return payment;
    }

    // READ ALL
    public List<Payment> getAllPayments() {
        return payments;
    }

    // READ BY ID
    public Payment getPaymentById(Long id) {
        return payments.stream()
                .filter(p -> p.getPaymentId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    // UPDATE
    public Payment updatePayment(Long id, Payment updatedPayment) {
        Payment existing = getPaymentById(id);

        existing.setPayerName(updatedPayment.getPayerName());
        existing.setAmount(updatedPayment.getAmount());
        existing.setPaymentMode(updatedPayment.getPaymentMode());
        existing.setStatus(updatedPayment.getStatus());

        return existing;
    }

    // DELETE
    public void deletePayment(Long id) {
        payments.removeIf(p -> p.getPaymentId().equals(id));
    }
}
