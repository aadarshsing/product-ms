package com.tcs.product_ms.service;


import com.tcs.product_ms.entity.Product;
import com.tcs.product_ms.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;


    public void save(Product product){
        productRepo.save(product);
    }

    public List<Product> getAllProduct(){
        return productRepo.findAll();
    }

    public Product findProductById(int id){
        return productRepo.findById(id).orElse(null);
    }

    public void delete(int id){
        productRepo.deleteById(id);
    }
}
