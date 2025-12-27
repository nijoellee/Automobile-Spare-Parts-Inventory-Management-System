package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepo categoryRepo;

    @Override
    public Category addCategory(Category category){ 
        return categoryRepo.save(category);
    }

    @Override
    public List<Category> getAllCategories(){
        return categoryRepo.findAll();
    }

    @Override
    public Category getCategoryById(Long id){
        return categoryRepo.findById(id).orElse(null);
    }
    
    @Override
    public Category updateCategory(Long id,Category category){
        if(categoryRepo.existsById(id)){
            Category found= categoryRepo.findById(id).orElse(null);
            found.setCategoryName(category.getCategoryName());
            return categoryRepo.save(found);
        }
        return null;
    }

    @Override
    public void deleteCategory(Long id){
        categoryRepo.deleteById(id);
    }

    @Override
    public Page<Category> paginatedPageNoPageSize(int pageNo, int pageSize) {
        Pageable pageable= PageRequest.of(pageNo, pageSize);
        return categoryRepo.findAll(pageable);
    }

    
}