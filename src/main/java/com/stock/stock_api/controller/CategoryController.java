package com.stock.stock_api.controller;

import com.stock.stock_api.model.Category;
import com.stock.stock_api.service.CategoryService;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/category")
public class CategoryController {
    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category){
        categoryService.createCategory(category);

        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories(){
        List allCategories =  categoryService.getAllCategories();

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(allCategories);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);

        return ResponseEntity.status(HttpStatus.OK).body("Borrado exitosamente");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> editCategory(@PathVariable Long id,@RequestBody Category category){
        Category categoryEdited = categoryService.editCategory(id,category);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(categoryEdited);
    }
}
