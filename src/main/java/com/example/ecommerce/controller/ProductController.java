    package com.example.ecommerce.controller;

    import com.example.ecommerce.dto.request.CreateProductRequest;
    import com.example.ecommerce.dto.request.UpdateProductRequest;
    import com.example.ecommerce.dto.response.ProductResponse;
    import com.example.ecommerce.service.ProductService;
    import com.example.ecommerce.wrapper.ApiResponse;

    import jakarta.validation.Valid;

    import lombok.RequiredArgsConstructor;

    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.Pageable;

    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;

    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/products")
    @RequiredArgsConstructor
    public class ProductController {

        private final ProductService service;

        @PostMapping
        public ResponseEntity<ApiResponse<ProductResponse>>
        createProduct(
                @Valid
                @RequestBody
                CreateProductRequest request) {

            ProductResponse response =
                    service.createProduct(request);

            return ResponseEntity.status(
                    HttpStatus.CREATED
            ).body(
                    ApiResponse.<ProductResponse>builder()
                            .success(true)
                            .message("Product created")
                            .data(response)
                            .build()
            );
        }

        @GetMapping("/{id}")
        public ResponseEntity<ApiResponse<ProductResponse>>
        getProduct(@PathVariable Long id) {

            ProductResponse response =
                    service.getProduct(id);

            return ResponseEntity.ok(
                    ApiResponse.<ProductResponse>builder()
                            .success(true)
                            .message("Product fetched")
                            .data(response)
                            .build()
            );
        }

        @GetMapping
        public ResponseEntity<Page<ProductResponse>>
        getAllProducts(
                Pageable pageable) {

            return ResponseEntity.ok(
                    service.getAllProducts(pageable)
            );
        }

        @PutMapping("/{id}")
        public ResponseEntity<ApiResponse<ProductResponse>>
        updateProduct(
                @PathVariable Long id,
                @Valid
                @RequestBody
                UpdateProductRequest request) {

            ProductResponse response =
                    service.updateProduct(
                            id,
                            request);

            return ResponseEntity.ok(
                    ApiResponse.<ProductResponse>builder()
                            .success(true)
                            .message("Product updated")
                            .data(response)
                            .build()
            );
        }


        @DeleteMapping("/{id}")
        public ResponseEntity<Void>
        deleteProduct(
                @PathVariable Long id) {

            service.deleteProduct(id);

            return ResponseEntity.noContent()
                    .build();
        }
    }