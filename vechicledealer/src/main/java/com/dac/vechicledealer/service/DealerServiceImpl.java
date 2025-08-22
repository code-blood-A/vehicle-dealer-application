package com.dac.vechicledealer.service;

import com.dac.vechicledealer.entity.Dealer;
import com.dac.vechicledealer.exception.VehicleDealerException;
import com.dac.vechicledealer.repository.DealerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DealerServiceImpl implements DealerService{

    @Autowired
    private Environment environment;

    @Autowired
    private DealerRepository dealerRepository;

    @Override
    public List<Dealer> getAll() throws VehicleDealerException {
        return dealerRepository.findAll();
    }

    @Override
    public Dealer getById(Long id) throws VehicleDealerException{
        System.out.println("request coming");

        Optional<Dealer> existingDealer = dealerRepository.findById(id);
        if(!existingDealer.isPresent()){
            throw new VehicleDealerException("error.dealer.notPresent");
        }
        return dealerRepository.findById(id).orElseThrow();
    }

    @Override
    public Dealer create(Dealer dealer)throws VehicleDealerException {
        Optional<Dealer> existingDealer = dealerRepository.findByEmail(dealer.getEmail());
        if(existingDealer.isPresent()){
            throw new VehicleDealerException("error.dealer.duplicate");
        }
        return dealerRepository.save(dealer);
    }

    @Override
    public Dealer update(Long id, Dealer dealer) throws VehicleDealerException{
        Optional<Dealer> existingDealer = dealerRepository.findById(id);

        if(!existingDealer.isPresent()){
            throw new VehicleDealerException("error.dealer.notPresent");
        }

        dealer.setId(id);
        return dealerRepository.save(dealer);
    }

    @Override
    public void delete(Long id)throws VehicleDealerException {
        Optional<Dealer> existingDealer = dealerRepository.findById(id);
        if(!existingDealer.isPresent()){
            throw new VehicleDealerException("error.dealer.notPresent");
        }
        dealerRepository.deleteById(id);
    }
}
