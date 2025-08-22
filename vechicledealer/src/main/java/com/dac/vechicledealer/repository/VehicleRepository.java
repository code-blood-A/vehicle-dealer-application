package com.dac.vechicledealer.repository;

import com.dac.vechicledealer.entity.SubscriptionType;
import com.dac.vechicledealer.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    // Fetch vehicles where dealer subscriptionType = PREMIUM
    List<Vehicle> findByDealer_SubscriptionType(SubscriptionType subscriptionType);
}
