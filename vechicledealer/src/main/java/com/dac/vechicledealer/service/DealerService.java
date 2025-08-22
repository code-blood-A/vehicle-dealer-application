package com.dac.vechicledealer.service;

import com.dac.vechicledealer.entity.Dealer;
import com.dac.vechicledealer.exception.VehicleDealerException;

import java.util.List;

public interface DealerService {
    List<Dealer> getAll() throws VehicleDealerException;
    Dealer getById(Long id)throws VehicleDealerException;
    Dealer create(Dealer dealer)throws VehicleDealerException;
    Dealer update(Long id, Dealer dealer)throws VehicleDealerException;
    void delete(Long id)throws VehicleDealerException;
}
