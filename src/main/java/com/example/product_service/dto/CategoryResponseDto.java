package com.example.product_service.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponseDto {
    private String categoryId;
    private String name;
    private String description;
}

