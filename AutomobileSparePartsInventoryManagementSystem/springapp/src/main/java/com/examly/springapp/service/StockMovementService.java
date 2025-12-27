package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.StockMovement;


public interface StockMovementService {

    public StockMovement addStockMovement(StockMovement stockMovement);

    public List<StockMovement> getAllStockMovement();

    public StockMovement getStockMovementById(Long id);
    

}