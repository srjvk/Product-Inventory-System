package org.springboot.productinventorysystem.controller;

import java.util.List;
import java.util.Optional;

import org.springboot.productinventorysystem.entity.Product;
import org.springboot.productinventorysystem.entity.ResponseStructure;
import org.springboot.productinventorysystem.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;
    
    @PostMapping(value="/productCreated")
    public ResponseEntity<ResponseStructure<Product>> createProduct(@RequestBody Product product){
    	return productService.createProduct(product);
    }
    
    @GetMapping(value="/getAllProduct")
    public ResponseEntity<ResponseStructure<List<Product>>> getAllProduct(){
    	return productService.getAllProduct();
    	
    }
    
    @GetMapping(value="/getproduct/{id}")
    public ResponseEntity<ResponseStructure<Optional<Product>>> getProductById(@PathVariable long id){
    	return productService.getProductById(id);
    }
    
    @PutMapping(value="/updateProduct/{id}")
    public ResponseEntity<ResponseStructure<Product>> updateProductById(@RequestBody Product product,@PathVariable long id){
    	return productService.updateProductById(product, id);
    	
    	
    }
    
    @DeleteMapping(value="/delete/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteById(@PathVariable long id){
    	return productService.deleteById(id);
    }

    }
