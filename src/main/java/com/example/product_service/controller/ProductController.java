package com.example.product_service.controller;

import com.example.product_service.dto.ProductRequestDto;
import com.example.product_service.dto.ProductResponseDto;
import com.example.product_service.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.lang.management.GarbageCollectorMXBean;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ProductResponseDto createProduct(@RequestBody ProductRequestDto  productRequestDto ) {
        return productService.createProduct(productRequestDto);
    }

    @GetMapping("/{productId}")
    public ProductResponseDto getProductById(@PathVariable String productId) {
        return productService.getProductById(productId);
    }

    @GetMapping
    List<ProductResponseDto> getAllProducts() {
        return productService.getAllProduct();
    }

    @PatchMapping("/{productId}/stock")
    public ProductResponseDto updateStock(@PathVariable String productId, @RequestParam Integer stockQuantity) {
        return productService.updateStock(productId, stockQuantity);

    }
}
