package com.warehouse.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.warehouse.management.DTO.ProductCreateRequest;
import com.warehouse.management.entity.Product;
import com.warehouse.management.exception.EntityNotFoundException;
import com.warehouse.management.mapper.ProductMapper;
import com.warehouse.management.repository.ProductRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImp implements ProductService {

    ProductRepository productRepository;
    ProductMapper productMapper;

    @Override
    public Product getProduct(Long productId) {
        Optional<Product> product = productRepository.findById(productId);
        return unwrapProduct(product, productId);
    }

    @Override
    public List<Product> getAllProducts() {
        return (List<Product>) productRepository.findAll();
    }

    @Override
    public Product createProduct(ProductCreateRequest request) {
        Product product = productMapper.toEntity(request);
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long productId, ProductCreateRequest request) {
        Product product = unwrapProduct(productRepository.findById(productId), productId);
        productMapper.updateProductFromDto(request, product);
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }

    static Product unwrapProduct(Optional<Product> entity, Long id) {
        if (entity.isPresent())
            return entity.get();
        throw new EntityNotFoundException(id,Product.class);
    }
}
