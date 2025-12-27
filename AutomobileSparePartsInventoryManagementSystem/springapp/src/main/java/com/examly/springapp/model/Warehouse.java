package com.examly.springapp.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long warehouseId;
    String name;
    String location;

    @OneToMany(mappedBy = "warehouse")
    @JsonIgnore
    List<StockEntry> stockEntries;

    @OneToMany(mappedBy="warehouse")
    @JsonIgnore
    List<StockMovement> movements;

    public Warehouse() {
    }
    public Warehouse(String name, String location, List<StockEntry> stockEntries, List<StockMovement> movements) {
        this.name = name;
        this.location = location;
        this.stockEntries = stockEntries;
        this.movements = movements;
    }
    public long getWarehouseId() {
        return warehouseId;
    }
    public void setWarehouseId(long warehouseId) {
        this.warehouseId = warehouseId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public List<StockEntry> getStockEntries() {
        return stockEntries;
    }
    public void setStockEntries(List<StockEntry> stockEntries) {
        this.stockEntries = stockEntries;
    }
    public List<StockMovement> getMovements() {
        return movements;
    }
    public void setMovements(List<StockMovement> movements) {
        this.movements = movements;
    }
    
    
    
}
