package com.example.productsearch.service;

import com.example.productsearch.model.Product;
import com.example.productsearch.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> search(String keyword) {
        return repo.findByNameContainingIgnoreCase(keyword);
    }

    public Product save(Product product) {
        return repo.save(product);
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
    public void update(Product product) {
        repo.save(product);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }
}