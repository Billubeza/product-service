package com.ctbe.product_service.service;

import com.ctbe.product_service.model.Product;
import com.ctbe.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAll() { return repository.findAll(); }
    
    public Product getById(Long id) { 
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Not Found")); 
    }

    public Product save(Product product) { return repository.save(product); }

    public void delete(Long id) { repository.deleteById(id); }
}