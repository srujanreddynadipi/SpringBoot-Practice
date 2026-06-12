package com.example.ecommerce.dto.request;

import jakarta.validation.constraints.*;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProductRequest {

    @NotBlank
    private String name;

    @Positive
    private Double price;

    @PositiveOrZero
    private Integer stock;
}