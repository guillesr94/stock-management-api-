package com.stock.stock_api.controller;

import com.stock.stock_api.model.Category;
import com.stock.stock_api.model.Product;
import com.stock.stock_api.service.ProductService;
import jakarta.persistence.Id;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;


    public ProductController(ProductService productService){
        this.productService = productService;
    }



    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
        productService.creteProduct(product);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(product);
    }


    @GetMapping
   public ResponseEntity<List<Product>> getAllProducts(){
        List listOfProducts = productService.getAllProducts();

        return ResponseEntity.status(HttpStatus.OK).body(listOfProducts);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Product> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/{id}")
        public ResponseEntity<Product> editProduct(@PathVariable Long id,@RequestBody Product product){
            Product editedProduct = productService.editProduct(id,product);

            return  ResponseEntity.status(HttpStatus.OK).body(product);
        }
    }


