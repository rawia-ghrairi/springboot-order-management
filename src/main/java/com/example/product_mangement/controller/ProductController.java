package com.example.product_mangement.controller;

import com.example.product_mangement.model.Product;
import com.example.product_mangement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductRepository productRepository;
    @GetMapping("/products")
    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }

    @PostMapping("/newProduct")
    public Product addProduct(@RequestBody Product product){
        return productRepository.save(product);
    }

    @DeleteMapping("/deleteProduct/{id}")
    public String  deleteProduct(@PathVariable Integer id){
        productRepository.deleteById(id);
        return "Delete with success";
    }

    @PutMapping("/updateProduct/{id}")
    public Product  deleteProduct(@PathVariable Integer id, @RequestBody Product product2){
        Product product=productRepository.getOne(id);
        product.setDescription(product2.getDescription());
        product.setNom(product2.getNom());
        product.setPrix(product2.getPrix());
        product.setQuantity(product2.getQuantity());
        return productRepository.save(product);
    }



}
