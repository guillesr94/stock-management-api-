package com.stock.stock_api.service;

import com.stock.stock_api.model.Category;
import com.stock.stock_api.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(Category category){

        categoryRepository.save(category);

        return category;
    }


    public List<Category> getAllCategories(){
        List <Category> allCategories = categoryRepository.findAll();

        return allCategories;
    }

    public void deleteCategory(Long id){
        categoryRepository.deleteById(id);
    }

    public Category editCategory(Long id,Category newCategory){
        Category  category = categoryRepository.findById(id).orElseThrow();

        category.setName(newCategory.getName());

        categoryRepository.save(category);
        return category;
    }
}
