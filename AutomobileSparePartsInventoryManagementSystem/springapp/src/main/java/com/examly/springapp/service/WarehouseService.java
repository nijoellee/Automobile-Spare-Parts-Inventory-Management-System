package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Warehouse;


public interface WarehouseService {
    public Warehouse addWarehouse(Warehouse warehouse);

    public List<Warehouse> getAllWarehouse();

    public Warehouse getById(Long id);

    public Warehouse updateWarehouse(Long id,Warehouse warehouse);

    public List<Warehouse> getWarehouseByLocation(String location);

    public List<Warehouse> getWarehouseByLocationAndName(String location,String name);
    
}