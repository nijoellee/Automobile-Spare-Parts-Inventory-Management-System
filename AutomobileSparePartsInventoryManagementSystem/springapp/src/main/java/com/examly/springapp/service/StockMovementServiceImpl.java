package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.StockMovement;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.StockMovementRepo;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class StockMovementServiceImpl implements StockMovementService{

    @Autowired
    StockMovementRepo stockMovementRepo;

    @Autowired
    ProductRepo productRepo;

    @Autowired
    WarehouseRepo warehouseRepo;

    @Override
    public StockMovement addStockMovement(StockMovement stockMovement){
        Product product = productRepo.findById(stockMovement.getProduct().getProductId()).orElse(null);
        Warehouse warehouse = warehouseRepo.findById(stockMovement.getWarehouse().getWarehouseId()).orElse(null);
        stockMovement.setProduct(product);
        stockMovement.setWarehouse(warehouse);
        return stockMovementRepo.save(stockMovement);
    }

    @Override
    public List<StockMovement> getAllStockMovement(){
        return stockMovementRepo.findAll();
    }

    @Override
    public StockMovement getStockMovementById(Long id){
        return stockMovementRepo.findById(id).orElse(null);
    }
    

}