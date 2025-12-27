package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.StockEntry;
import com.examly.springapp.service.StockEntryService;

@RestController
@RequestMapping("/api/stockEntries")
public class StockEntryController {

    @Autowired
    StockEntryService stockEntryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockEntry saveStockEntry(@RequestBody StockEntry stockEntry){
        return stockEntryService.addStockEntryService(stockEntry); 
    }

    @GetMapping
    public List<StockEntry> getAllStockEntries(){
        return stockEntryService.getAllStockEntries();
    }

    @GetMapping("/{id}")
    public StockEntry getStockEntryById(@PathVariable Long id){
        return stockEntryService.getStockEntryById(id);
    }
    
}