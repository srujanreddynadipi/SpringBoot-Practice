package com.example.ecommerce.service;

import com.example.ecommerce.dto.request.CreateProductRequest;
import com.example.ecommerce.dto.request.UpdateProductRequest;
import com.example.ecommerce.dto.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {

    ProductResponse createProduct(
            CreateProductRequest request);

    ProductResponse getProduct(Long id);

    Page<ProductResponse> getAllProducts(
            Pageable pageable);

    void deleteProduct(Long id);

    ProductResponse updateProduct(
            Long id,
            UpdateProductRequest request);
}