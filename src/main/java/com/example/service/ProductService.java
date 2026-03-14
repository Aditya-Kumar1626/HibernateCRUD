package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Product;
import com.example.repository.ProductRepository;

@Service

public class ProductService {

    @Autowired
    ProductRepository repo;

    public Product saveProduct(Product p){
        return repo.save(p);
    }

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getProduct(int id){
        return repo.findById(id).orElse(null);
    }

    public Product updateProduct(Product p){
        return repo.save(p);
    }

    public void deleteProduct(int id){
        repo.deleteById(id);
    }
}