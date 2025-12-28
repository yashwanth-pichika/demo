package com.yashdemo.demo.Service;


import com.yashdemo.demo.model.Product;
import com.yashdemo.demo.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;
//    List<Product> product = new ArrayList<>(Arrays.asList(new Product(101,"real me",20000),
//                                          new Product(102,"charger",1000),
//                                          new Product(103,"laptop",60000)));
     public List<Product> getProducts(){

         return repo.findAll();
     }

    public Product getProductById(int prodId) {
         return repo.findById(prodId).orElse(new Product());
    }
    public void addProduct(Product prod){
         repo.save(prod);
    }

    public void updateProduct(com.yashdemo.demo.model.Product prod) {
          repo.save(prod);
    }

    public void deleteProduct(int prodId) {
        repo.deleteById(prodId);
    }
}
