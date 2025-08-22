package com.dac.vechicledealer.service;


import com.dac.vechicledealer.entity.*;
import com.dac.vechicledealer.repository.PaymentRepository;
import com.dac.vechicledealer.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@EnableAsync
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private final PaymentRepository paymentRepository;

    @Override
    public Payment initiatePayment(Long dealerId, Double amount, PaymentMethod method) {
        Payment payment = Payment.builder()
                .dealerId(dealerId)
                .amount(amount)
                .method(method)
                .status(PaymentStatus.PENDING)
                .build();

        payment = paymentRepository.save(payment);

        // Simulate async callback
        simulateCallback(payment);

        return payment;
    }

    @Async
    public void simulateCallback(Payment payment) {
        CompletableFuture.runAsync(() -> {
            try {
                Thread.sleep(5000); // wait 5 sec
                payment.setStatus(PaymentStatus.SUCCESS);
                paymentRepository.save(payment);
                System.out.println("Payment " + payment.getId() + " marked SUCCESS");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
    }
}
