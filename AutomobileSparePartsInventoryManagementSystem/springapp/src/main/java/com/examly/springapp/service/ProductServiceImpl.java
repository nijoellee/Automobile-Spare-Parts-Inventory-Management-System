package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepo productRepo;

    @Autowired
    CategoryRepo categoryRepo;

    @Override
    public Product addProduct(Product product){
        Category category = categoryRepo.findById(product.getCategory().getCategoryId()).orElse(null);
        product.setCategory(category);
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }

    @Override
    public Product getProductById(Long id){
        return productRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
    }

    @Override
    public Product updateProduct(Long id,Product product){
        
        Product updated=productRepo.findById(id).orElse(null);
        if(updated == null){
            return null;
        }
        updated.setProductName(product.getProductName());
        updated.setDescription(product.getDescription());
        return productRepo.save(updated);
    }

    @Override
    public List<Product> getByCategoryName(String name){
        return productRepo.findByCategory_CategoryName(name);
    }

    @Override
    public List<Product> getByProductName(String name){
        return productRepo.findByProductName(name);
    }

} 