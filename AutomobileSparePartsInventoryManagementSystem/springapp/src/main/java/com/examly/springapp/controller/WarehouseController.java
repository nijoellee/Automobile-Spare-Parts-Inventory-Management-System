package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.service.WarehouseService;
@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    @Autowired
    WarehouseService warehouseService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Warehouse saveWarehouse(@RequestBody Warehouse warehouse){
        return warehouseService.addWarehouse(warehouse);
    }

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouse(){
        List<Warehouse> warehouses= warehouseService.getAllWarehouse();
        return new ResponseEntity<>(warehouses,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Long id){
        Warehouse warehouse = warehouseService.getById(id);
        if(warehouse == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(warehouse,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(@PathVariable Long id,@RequestBody Warehouse update){
        Warehouse warehouse = warehouseService.updateWarehouse(id, update);
        if(warehouse == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(warehouse,HttpStatus.OK);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<?> getWarehouseByLocation(@PathVariable String location){
        List<Warehouse> warehouse = warehouseService.getWarehouseByLocation(location);
        if(warehouse.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No warehouses found at location: "+location);
        }
        return new ResponseEntity<>(warehouse,HttpStatus.OK);
    }

    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>> getWarehouseByLocationAndName(@PathVariable String location,@PathVariable String name){
        List<Warehouse> warehouse = warehouseService.getWarehouseByLocationAndName(location, name);
        if(warehouse.isEmpty()){ 
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(warehouse,HttpStatus.OK);
    }

}