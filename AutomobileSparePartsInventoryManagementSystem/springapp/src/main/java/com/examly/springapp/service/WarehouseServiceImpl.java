package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    WarehouseRepo warehouseRepo;

    public Warehouse addWarehouse(Warehouse warehouse){
        return warehouseRepo.save(warehouse);
    }

    public List<Warehouse> getAllWarehouse(){
        return warehouseRepo.findAll();
    }

    public Warehouse getById(Long id){
        return warehouseRepo.findById(id).orElse(null);
    }

    public Warehouse updateWarehouse(Long id,Warehouse warehouse){
        if(warehouseRepo.existsById(id)){
            Warehouse found= warehouseRepo.findById(id).orElse(null);
            found.setName(warehouse.getName());
            found.setLocation(warehouse.getLocation());
            return warehouseRepo.save(found);
        }
        return null;
    }

    public List<Warehouse> getWarehouseByLocation(String location){
        return warehouseRepo.findByLocation(location);
    }

    public List<Warehouse> getWarehouseByLocationAndName(String location,String name){
        return warehouseRepo.findByLocationAndName(location, name);
    }
    
    
}