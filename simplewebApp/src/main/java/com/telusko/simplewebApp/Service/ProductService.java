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
        return repo.findById(prodId).orElse(new Product(prodId,"Unknown", 0));
    }

    public void addProduct(Product prod) {
        repo.save(prod);
    }

    public void updateProduct(int prodId, Product prod) {
        if (repo.existsById(prodId)) {
            Product existingProduct = repo.findById(prodId).orElseThrow(() -> new RuntimeException("Product not found"));
            existingProduct.setProdName(prod.getProdName());
            existingProduct.setProdPrice(prod.getProdPrice());
            repo.save(existingProduct);
        } else {
            throw new RuntimeException("Product not found with id " + prodId);
        }
    }


    public void deleteProduct(int prodId) {
        repo.deleteById(prodId);
}
}
