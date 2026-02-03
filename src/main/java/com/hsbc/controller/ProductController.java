package com.hsbc.controller;

import com.hsbc.entity.Product;
import com.hsbc.exception.InvalidException;
import com.hsbc.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@CrossOrigin("*")
public class ProductController {
    ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }
    @GetMapping
    public List<Product> findAllProducts(){
        List<Product> products= productService.findAllProduct();
        return products;
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable Integer id) throws InvalidException {
            Product product = productService.findProduct(id);

            return ResponseEntity.ok(product);

    }

//    @PostMapping
//    public List<Product> insertProducts(){
//        LIst<Product>
//    }
}
