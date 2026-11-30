package com.maheshwari.twotier.service;

import com.maheshwari.twotier.dto.ProductRequestDto;
import com.maheshwari.twotier.dto.ProductResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto requestDto);

    Page<ProductResponseDto> getAllProducts(Pageable pageable);

    ProductResponseDto getProductById(Long id);

    ProductResponseDto getProductBySku(String sku);

    Page<ProductResponseDto> getProductsByCategory(String category, Pageable pageable);

    List<ProductResponseDto> searchProducts(String keyword);

    ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto);

    void deleteProduct(Long id);
}
