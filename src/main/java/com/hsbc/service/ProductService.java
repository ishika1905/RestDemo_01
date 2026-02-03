package com.hsbc.service;

import com.hsbc.entity.Product;
import com.hsbc.exception.InvalidException;
import com.hsbc.repo.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public Product saveProduct(Product product){
        return productRepo.save(product);
    }
    public Product findProduct(int id) throws InvalidException{
        Optional<Product>optProduct=productRepo.findById(id);
        Product product=optProduct.orElseThrow(
                ()->new InvalidException("Invalid id "+id)
        );
        return product;
    }
    public Product updateProduct(Product product) throws InvalidException{
        findProduct(product.getId());
        return productRepo.save(product);
    }
    public Product deleteProduct(int id) throws InvalidException{
        Product product =findProduct(id);
        productRepo.deleteById(id);
        return product;
    }
//    public Product find(int id){
//        findall();
//        return
//    }

    public List<Product> findAllProduct(){
        return productRepo.findAll();
    }
    public List<Product>findProductByName(String name){
        List<Product> products = productRepo.findByName(name);
        return products;

    }
//    public String insertProduct(int id,String name,String manufactor){
//
//    }



    public List<Product>findProductByPartialName(String name){
        return productRepo.findByPartialName(name);
    }
}
