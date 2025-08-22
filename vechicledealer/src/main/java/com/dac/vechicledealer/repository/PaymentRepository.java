package com.dac.vechicledealer.repository;

import com.dac.vechicledealer.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
