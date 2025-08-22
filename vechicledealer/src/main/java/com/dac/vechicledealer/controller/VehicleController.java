package com.dac.vechicledealer.controller;


import com.dac.vechicledealer.entity.SubscriptionType;
import com.dac.vechicledealer.entity.Vehicle;
import com.dac.vechicledealer.exception.VehicleDealerException;
import com.dac.vechicledealer.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicle-api")
public class VehicleController {

    @Autowired
    private Environment environment;

    @Autowired
    private VehicleService vehicleService;

    // Create Vehicle
    @PostMapping(value = "/createVehicle")
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) throws VehicleDealerException {

        return ResponseEntity.ok(vehicleService.createVehicle(vehicle));
    }

    // Get all vehicles
    @GetMapping(value = "vehicles")
    public ResponseEntity<List<Vehicle>> getAllVehicles() throws VehicleDealerException {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    // Get vehicle by ID
    @GetMapping(value = "/vehicle/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) throws VehicleDealerException  {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    // Update vehicle
    @PutMapping(value = "/updateVehicle/{id}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle) throws VehicleDealerException  {
        return ResponseEntity.ok(vehicleService.updateVehicle(id, vehicle));
    }

    // Delete vehicle
    @DeleteMapping(value = "deleteVehicle/{id}")
    public ResponseEntity<String> deleteVehicle(@PathVariable Long id) throws VehicleDealerException  {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.ok("Vehicle deleted successfully.");
    }

    // Special API → Get vehicles belonging to PREMIUM dealers
    @GetMapping(value = "/vehicle/subscription/{subscriptionType}")
    public ResponseEntity<List<Vehicle>> getVehiclesByPremiumDealers(@PathVariable SubscriptionType subscriptionType) throws VehicleDealerException  {
        return ResponseEntity.ok(vehicleService.getVehiclesByPremiumDealers(subscriptionType));
    }
}
