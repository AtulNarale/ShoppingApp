package com.example.product_service.service;

import com.example.product_service.dto.ProductRequestDto;
import com.example.product_service.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {

   ProductResponseDto createProduct(ProductRequestDto productRequestDto);
   ProductResponseDto getProductById(String productId);

   List<ProductResponseDto> getAllProduct();
   ProductResponseDto updateStock(String productId,Integer stockQuantity);



}
