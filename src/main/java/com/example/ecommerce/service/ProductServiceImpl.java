package com.example.ecommerce.service;

import com.example.ecommerce.dto.request.CreateProductRequest;
import com.example.ecommerce.dto.request.UpdateProductRequest;
import com.example.ecommerce.dto.response.ProductResponse;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.exception.ResourceNotFoundException;
import com.example.ecommerce.mapper.ProductMapper;
import com.example.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl
        implements ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;
//<------------------ create product ----------------------->
    @Override
    public ProductResponse createProduct(
            CreateProductRequest request) {

        Product product =
                mapper.toEntity(request);

        Product saved =
                repository.save(product);

        return mapper.toResponse(saved);
    }

    @Override
    @Cacheable(
            value = "products",
            key = "#id"
    )

    //<------------------get product ----------------------->

    public ProductResponse getProduct(Long id) {

        log.info(
                "Fetching product {} from database",
                id);

        Product product =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Product not found"));

        return mapper.toResponse(product);
    }

    //<------------------get all product ----------------------->

    @Override
    public Page<ProductResponse>
    getAllProducts(Pageable pageable) {

        return repository
                .findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    @CachePut(
            value = "products",
            key = "#id"
    )

    //<------------------update product ----------------------->

    public ProductResponse updateProduct(
            Long id,
            UpdateProductRequest request) {

        Product product =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Product not found"));

        mapper.updateProductFromDto(
                request,
                product);

        Product updated =
                repository.save(product);

        log.info(
                "Updated product {} and cache",
                id);

        return mapper.toResponse(updated);
    }

    //<------------------delete product ----------------------->

    @Override
    @CacheEvict(
            value = "products",
            key = "#id"
    )
    public void deleteProduct(Long id) {

        Product product =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Product not found"));

        repository.delete(product);
        log.info(
                "Deleted product {} and removed cache",
                id);
    }
}