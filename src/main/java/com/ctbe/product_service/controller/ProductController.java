package com.ctbe.product_service.controller;

import com.ctbe.product_service.model.Product;
import com.ctbe.product_service.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAll() { return service.getAll(); }

    @PostMapping
    public Product create(@RequestBody Product product) { return service.save(product); }

    @GetMapping("/{id}")
    public Product getOne(@PathVariable Long id) { return service.getById(id); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}