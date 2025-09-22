package com.ra.controller;

import com.ra.model.Product;
import com.ra.model.ProductList;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final List<Product> products = Arrays.asList(
           new Product(1,"product1","bth"),
            new Product(2,"product2","medium"),
            new Product(3,"product3","large")

    );

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE,value = "/json")
    public List<Product> findAll() {
        return products;
    }

    @GetMapping(produces = MediaType.APPLICATION_XML_VALUE,value = "/xml")
    public ProductList getProductAll2() {
        return new ProductList(products);
    }
}
