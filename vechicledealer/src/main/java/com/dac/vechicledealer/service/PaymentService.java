package com.dac.vechicledealer.service;

import com.dac.vechicledealer.entity.Payment;
import com.dac.vechicledealer.entity.PaymentMethod;

public interface PaymentService {
    Payment initiatePayment(Long dealerId, Double amount, PaymentMethod method);
}
