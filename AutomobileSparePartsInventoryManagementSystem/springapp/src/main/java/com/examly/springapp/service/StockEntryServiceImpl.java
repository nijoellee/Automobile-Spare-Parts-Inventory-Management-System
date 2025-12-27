package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.StockEntry;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.StockEntryRepo;
import com.examly.springapp.repository.WarehouseRepo;
@Service
public class StockEntryServiceImpl implements StockEntryService{

    @Autowired
    StockEntryRepo stockEntryRepo;

    @Autowired
    ProductRepo productRepo;

    @Autowired
    WarehouseRepo warehouseRepo;

    @Override
    public StockEntry addStockEntryService(StockEntry stockEntry) {
        // fetch full Product and Warehouse from DB
        Product product = productRepo.findById(stockEntry.getProduct().getProductId()).orElse(null);
        Warehouse warehouse = warehouseRepo.findById(stockEntry.getWarehouse().getWarehouseId()).orElse(null);

        stockEntry.setProduct(product);
        stockEntry.setWarehouse(warehouse);

        // save
        return stockEntryRepo.save(stockEntry);
    }

    @Override
    public List<StockEntry> getAllStockEntries() {
        return stockEntryRepo.findAll();
    }

    @Override
    public StockEntry getStockEntryById(Long id) {
        return stockEntryRepo.findById(id).orElse(null);
    }
    
}