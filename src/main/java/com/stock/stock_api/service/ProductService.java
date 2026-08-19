package com.stock.stock_api.service;

import com.stock.stock_api.model.Category;
import com.stock.stock_api.model.Product;
import com.stock.stock_api.repository.CategoryRepository;
import com.stock.stock_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }


    public Product creteProduct(Product product) {

        productRepository.save(product);
        return product;
    }

    public List<Product> getAllProducts() {
        List<Product> listOfProducts = productRepository.findAll();
        return listOfProducts;
    }


    public void deleteProduct(Long id) {
      productRepository.deleteById(id);

    }

    public Product editProduct(Long id, Product editedProduct) {
    Product product = productRepository.findById(id).orElseThrow();

    product.setName(editedProduct.getName());
    product.setPrice(editedProduct.getPrice());

    productRepository.save(product);
    return product;
    }
}