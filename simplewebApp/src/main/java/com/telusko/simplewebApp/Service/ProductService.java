package com.telusko.simplewebApp.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.simplewebApp.ProductRepo;
import com.telusko.simplewebApp.Model.Product;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;

    //List<Product> products = new ArrayList<>(Arrays.asList(
    //      new Product(101, "Iphone", 50000), 
    //      new Product(102, "Canon Camera", 70000),
    //      new Product(103, "Shure Mic", 40000)));

    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(new Product(null, null, prodId));
    }

    public void addProduct(Product prod) {
        repo.save(prod);
    }

    public void updateProduct(Product prod) {
        repo.save(prod);
    }

    public void deleteProduct(int prodId) {
        repo.deleteById(prodId);
}
}

