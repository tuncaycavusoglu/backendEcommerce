package com.shoevault.ecommerce.service;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.entity.*;
import com.shoevault.ecommerce.exception.ResourceNotFoundException;
import com.shoevault.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final ReviewRepository reviewRepository;

    public ProductService(ProductRepository productRepository, ReviewRepository reviewRepository) {
        this.productRepository = productRepository;
        this.reviewRepository = reviewRepository;
    }

    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün", id));
        return toDTO(product);
    }

    private ProductDTO toDTO(Product product) {
        Double avgRating = reviewRepository.findAverageRatingByProductId(product.getId());
        Long reviewCount = reviewRepository.countByProductId(product.getId());

        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .brand(product.getBrand())
                .categoryId(product.getCategory().getSlug())
                .categoryName(product.getCategory().getName())
                .basePrice(product.getBasePrice())
                .description(product.getDescription())
                .imageUrl(product.getImageUrl())
                .variants(product.getVariants().stream()
                        .map(v -> VariantDTO.builder()
                                .id(v.getId())
                                .size(v.getSize())
                                .stockQuantity(v.getStockQuantity())
                                .build())
                        .collect(Collectors.toList()))
                .averageRating(avgRating != null ? avgRating : 0.0)
                .reviewCount(reviewCount != null ? reviewCount : 0L)
                .build();
    }
}
