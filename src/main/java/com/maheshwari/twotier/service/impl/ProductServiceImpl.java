package com.maheshwari.twotier.service.impl;

import com.maheshwari.twotier.dto.ProductRequestDto;
import com.maheshwari.twotier.dto.ProductResponseDto;
import com.maheshwari.twotier.entity.Product;
import com.maheshwari.twotier.exception.DuplicateResourceException;
import com.maheshwari.twotier.exception.ResourceNotFoundException;
import com.maheshwari.twotier.repository.ProductRepository;
import com.maheshwari.twotier.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponseDto createProduct(ProductRequestDto requestDto) {
        if (productRepository.existsBySku(requestDto.getSku())) {
            throw new DuplicateResourceException("Product with SKU '" + requestDto.getSku() + "' already exists");
        }

        Product product = Product.builder()
                .sku(requestDto.getSku().toUpperCase().trim())
                .name(requestDto.getName().trim())
                .description(requestDto.getDescription())
                .category(requestDto.getCategory().trim())
                .price(requestDto.getPrice())
                .stockQuantity(requestDto.getStockQuantity())
                .build();

        Product savedProduct = productRepository.save(product);
        return mapToDto(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(this::mapToDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return mapToDto(product);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto getProductBySku(String sku) {
        Product product = productRepository.findBySku(sku.toUpperCase().trim())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with SKU: " + sku));
        return mapToDto(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> getProductsByCategory(String category, Pageable pageable) {
        return productRepository.findByCategoryIgnoreCase(category, pageable).map(this::mapToDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDto> searchProducts(String keyword) {
        return productRepository.searchByKeyword(keyword)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        // Check SKU uniqueness if changed
        if (!existingProduct.getSku().equalsIgnoreCase(requestDto.getSku())
                && productRepository.existsBySku(requestDto.getSku())) {
            throw new DuplicateResourceException("Product with SKU '" + requestDto.getSku() + "' already exists");
        }

        existingProduct.setSku(requestDto.getSku().toUpperCase().trim());
        existingProduct.setName(requestDto.getName().trim());
        existingProduct.setDescription(requestDto.getDescription());
        existingProduct.setCategory(requestDto.getCategory().trim());
        existingProduct.setPrice(requestDto.getPrice());
        existingProduct.setStockQuantity(requestDto.getStockQuantity());

        Product updatedProduct = productRepository.save(existingProduct);
        return mapToDto(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    private ProductResponseDto mapToDto(Product product) {
        return ProductResponseDto.builder()
                .id(product.getId())
                .sku(product.getSku())
                .name(product.getName())
                .description(product.getDescription())
                .category(product.getCategory())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
