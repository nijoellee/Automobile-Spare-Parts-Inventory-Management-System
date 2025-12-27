package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.StockEntry;

public interface StockEntryService {
    public StockEntry addStockEntryService(StockEntry stockEntry);

    public List<StockEntry> getAllStockEntries();

    public StockEntry getStockEntryById(Long id);
}