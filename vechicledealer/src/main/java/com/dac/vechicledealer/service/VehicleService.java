package com.dac.vechicledealer.service;

import com.dac.vechicledealer.entity.SubscriptionType;
import com.dac.vechicledealer.entity.Vehicle;
import com.dac.vechicledealer.exception.VehicleDealerException;

import java.util.List;

public interface VehicleService {
    Vehicle createVehicle(Vehicle vehicle) throws VehicleDealerException;
    List<Vehicle> getAllVehicles() throws VehicleDealerException;
    Vehicle getVehicleById(Long id) throws VehicleDealerException;
    Vehicle updateVehicle(Long id, Vehicle vehicle) throws VehicleDealerException;
    void deleteVehicle(Long id) throws VehicleDealerException;

    // ✅ Special method
    List<Vehicle> getVehiclesByPremiumDealers(SubscriptionType subscriptionType)  throws VehicleDealerException;
}
