package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.StockMovement;
import com.examly.springapp.service.StockMovementService;

@RestController
@RequestMapping("/api/stockMovements")
public class StockMovementController {

    @Autowired
    StockMovementService stockMovementService;

    @PostMapping
    public StockMovement saveStockMovement(@RequestBody StockMovement stockMovement){
        return stockMovementService.addStockMovement(stockMovement);
    }

    @GetMapping
    public List<StockMovement> getAllStockMovements(){
        return stockMovementService.getAllStockMovement();
    }

    @GetMapping("/{id}")
    public StockMovement getStockMovementById(@PathVariable Long id){
        return stockMovementService.getStockMovementById(id);
    }
}