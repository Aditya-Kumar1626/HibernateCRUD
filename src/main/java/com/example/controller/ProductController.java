package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Product;
import com.example.service.ProductService;

@RestController

@RequestMapping("/products")

public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping("/add")

    public Product addProduct(@RequestBody Product p){
        return service.saveProduct(p);
    }

    @GetMapping("/all")

    public List<Product> getProducts(){
        return service.getAllProducts();
    }

    @GetMapping("/{id}")

    public Product getProduct(@PathVariable int id){
        return service.getProduct(id);
    }

    @PutMapping("/update")

    public Product update(@RequestBody Product p){
        return service.updateProduct(p);
    }

    @DeleteMapping("/delete/{id}")

    public String delete(@PathVariable int id){

        service.deleteProduct(id);

        return "Product deleted";
    }
}