package com.tcs.product_ms.controller;


import com.tcs.product_ms.entity.Product;
import com.tcs.product_ms.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> products = productService.getAllProduct();
        if(products.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return new ResponseEntity<>(products,HttpStatus.OK);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<Product> findProductById(@PathVariable int id){
        Product product = productService.findProductById(id);
        if(product != null){
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping
    public ResponseEntity saveProduct( @RequestBody Product product){
        productService.save(product);
        return new ResponseEntity(HttpStatus.CREATED);

    }

    @PutMapping("{id}")
    public ResponseEntity updateProduct(@PathVariable int id, @RequestBody Product product){
        Product existingProduct = productService.findProductById(id);

        if(existingProduct != null){
            productService.save(product);
            return new ResponseEntity(HttpStatus.OK);
        }
        else{
            return new ResponseEntity(HttpStatus.NOT_FOUND);
        }

    }

    @DeleteMapping("{id}")
    public ResponseEntity deleteProductById(@PathVariable int id){
        Product product = productService.findProductById(id);
        if(product != null){
            productService.delete(id);
            return new ResponseEntity(HttpStatus.OK);
        }
        else{
            return new ResponseEntity(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("quantity/{id}/{quantity}")
    public ResponseEntity<Product> updateQualtity(@PathVariable int id, @PathVariable("quantity") int productQuantity){

        Product product = productService.findProductById(id);
        product.setProductquantity(product.getProductquantity()-productQuantity);
        productService.save(product);
        if(product != null){
            return new ResponseEntity<>(product,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
