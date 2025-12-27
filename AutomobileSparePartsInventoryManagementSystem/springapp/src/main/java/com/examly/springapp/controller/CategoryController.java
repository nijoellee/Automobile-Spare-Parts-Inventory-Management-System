package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;


@RestController
@RequestMapping("/api/categories")
 public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Category addOneCategory(@RequestBody Category category){
        return categoryService.addCategory(category);
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories(){ 
        List<Category> categories=categoryService.getAllCategories(); 
        if (categories.isEmpty()){ 
            return ResponseEntity.noContent().build(); 
        } 
        return ResponseEntity.ok(categories); 
    }

    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Long id){
        return categoryService.getCategoryById(id);
    }

    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Long id,@RequestBody Category category){
        return categoryService.updateCategory(id, category);
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
    }

    @GetMapping("/page/{pageNo}/{pageSize}")
    public Page<Category> paginatedPageNoPageSize(@PathVariable int pageNo,@PathVariable int pageSize){
        return categoryService.paginatedPageNoPageSize(pageNo, pageSize);
    }
 }