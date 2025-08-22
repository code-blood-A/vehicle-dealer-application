package com.dac.vechicledealer.service;

import com.dac.vechicledealer.entity.SubscriptionType;
import com.dac.vechicledealer.entity.Vehicle;
import com.dac.vechicledealer.exception.VehicleDealerException;
import com.dac.vechicledealer.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;


    @Override
    public Vehicle createVehicle(Vehicle vehicle) throws VehicleDealerException {
        Optional<Vehicle> existingVehicle = vehicleRepository.findById(vehicle.getId());
        if(!existingVehicle.isPresent()){
            throw new VehicleDealerException("error.vehicle.duplicate");
        }
        return vehicleRepository.save(vehicle);
    }

    @Override
    public List<Vehicle> getAllVehicles()  throws VehicleDealerException{
        return vehicleRepository.findAll();
    }

    @Override
    public Vehicle getVehicleById(Long id)  throws VehicleDealerException{
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id " + id));
    }

    @Override
    public Vehicle updateVehicle(Long id, Vehicle vehicle) throws VehicleDealerException {
        Vehicle existingVehicle = getVehicleById(id);
        existingVehicle.setModel(vehicle.getModel());
        existingVehicle.setPrice(vehicle.getPrice());
        existingVehicle.setStatus(vehicle.getStatus());
        existingVehicle.setDealer(vehicle.getDealer());
        return vehicleRepository.save(existingVehicle);
    }

    @Override
    public void deleteVehicle(Long id) throws VehicleDealerException {
        Vehicle existingVehicle = getVehicleById(id);
        vehicleRepository.delete(existingVehicle);
    }

    @Override
    public List<Vehicle> getVehiclesByPremiumDealers(SubscriptionType subscriptionType) throws VehicleDealerException {
        return vehicleRepository.findByDealer_SubscriptionType(subscriptionType);
    }
}

