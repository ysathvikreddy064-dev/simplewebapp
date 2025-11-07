package com.telusko.simplewebApp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.telusko.simplewebApp.Model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {

    void save(int prod);


}