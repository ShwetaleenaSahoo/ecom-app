package com.backend.ecom_backend.service;

import com.backend.ecom_backend.model.Product;
import com.backend.ecom_backend.repo.ProductRepo;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Product> getAllProducts(){
       return productRepo.findAll();
    }

    public @Nullable Product getProductsById(int id) {
        return productRepo.findById(id).orElse(null);
    }


    public List<Product> searchProducts(String keyword) {
        return productRepo.searchProducts(keyword);
    }
}
