package com.dac.vechicledealer.controller;

import com.dac.vechicledealer.entity.Dealer;
import com.dac.vechicledealer.exception.VehicleDealerException;
import com.dac.vechicledealer.service.DealerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/dealer-api")
public class DealerController {

    @Autowired
    private DealerService dealerService;

    @Autowired
    private Environment environment;



    @GetMapping(value="/dealers")
    public List<Dealer> getAll() throws VehicleDealerException {
        return dealerService.getAll();
    }

    @GetMapping(value = "/getDealer/{id}")
    public ResponseEntity<Dealer> getById(@PathVariable Long id) throws VehicleDealerException{
        System.out.println("request coming in api");
        try{
            Dealer dealer = dealerService.getById(id);
            return new ResponseEntity<>(dealer, HttpStatusCode.valueOf(200));
        }catch (VehicleDealerException e){
            String errorMessage = environment.getProperty("error.dealer.notPresent");
            return new ResponseEntity<>(null, HttpStatusCode.valueOf(300));
        }
    }

    @PostMapping(value = "/dealer/register")
    public ResponseEntity<String> create(@RequestBody Dealer dealer)throws VehicleDealerException {
        try{
            Long id = dealerService.create(dealer).getId();
            String successMessage = environment.getProperty("API_REGISTRATION_SUCCESS") +" " + id;
            return new ResponseEntity<>(successMessage, HttpStatusCode.valueOf(201));
        } catch (VehicleDealerException e) {
            String errorMessage = environment.getProperty(e.getMessage());
            return new ResponseEntity<>(errorMessage, HttpStatusCode.valueOf(300));
        }
    }

    @PutMapping(value="updateDealer/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody Dealer dealer)throws VehicleDealerException {
        try{
            Long dealerId = dealerService.update(id, dealer).getId();
            String successMessage = "updated successfully with id: " + dealerId;
            return new ResponseEntity<>(successMessage, HttpStatusCode.valueOf(204));
        }catch (VehicleDealerException e){
            String errorMessage = environment.getProperty(e.getMessage());
            return new ResponseEntity<>(errorMessage, HttpStatusCode.valueOf(300));
        }
    }

    @DeleteMapping(value = "deleteDealer/{id}")
    public void delete(@PathVariable Long id)throws VehicleDealerException {
        dealerService.delete(id);
    }
}
