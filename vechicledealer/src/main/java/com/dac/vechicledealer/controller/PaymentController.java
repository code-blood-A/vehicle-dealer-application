package com.dac.vechicledealer.controller;

import com.dac.vechicledealer.entity.Payment;
import com.dac.vechicledealer.entity.PaymentMethod;
import com.dac.vechicledealer.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    @Autowired
    private final PaymentService paymentService;

    @PostMapping("/initiate")
    public ResponseEntity<Payment> initiatePayment(
            @RequestParam Long dealerId,
            @RequestParam Double amount,
            @RequestParam PaymentMethod method) {
        Payment payment = paymentService.initiatePayment(dealerId, amount, method);
        return ResponseEntity.ok(payment);
    }
}
