package com.warehouse.management.service;

import java.util.List;

import com.warehouse.management.DTO.ProductCreateRequest;
import com.warehouse.management.entity.Product;

public interface ProductService {
    Product getProduct(Long productId);
    List<Product> getAllProducts();
    Product createProduct(ProductCreateRequest request);
    Product updateProduct(Long productId, ProductCreateRequest request);
    void deleteProduct(Long productId);
}
