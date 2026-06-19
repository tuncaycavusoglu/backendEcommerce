package com.shoevault.ecommerce.service;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.entity.*;
import com.shoevault.ecommerce.exception.ResourceNotFoundException;
import com.shoevault.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class AdminService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final VariantRepository variantRepository;

    public AdminService(ProductRepository productRepository,
                        CategoryRepository categoryRepository,
                        VariantRepository variantRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.variantRepository = variantRepository;
    }

    @Transactional
    public ProductDTO createProduct(AdminProductCreateDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Kategori", dto.getCategoryId()));

        Product product = Product.builder()
                .name(dto.getName())
                .brand(dto.getBrand())
                .category(category)
                .basePrice(dto.getBasePrice())
                .description(dto.getDescription())
                .imageUrl(dto.getImageUrl() != null ? dto.getImageUrl() : "/images/shoe_default.png")
                .variants(new ArrayList<>())
                .build();

        if (dto.getVariants() != null) {
            for (AdminProductCreateDTO.VariantCreateDTO vDto : dto.getVariants()) {
                Variant variant = Variant.builder()
                        .product(product)
                        .size(vDto.getSize())
                        .stockQuantity(vDto.getStockQuantity())
                        .build();
                product.getVariants().add(variant);
            }
        }

        Product saved = productRepository.save(product);

        return ProductDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .brand(saved.getBrand())
                .categoryId(category.getSlug())
                .categoryName(category.getName())
                .basePrice(saved.getBasePrice())
                .description(saved.getDescription())
                .imageUrl(saved.getImageUrl())
                .variants(saved.getVariants().stream()
                        .map(v -> VariantDTO.builder()
                                .id(v.getId())
                                .size(v.getSize())
                                .stockQuantity(v.getStockQuantity())
                                .build())
                        .collect(Collectors.toList()))
                .averageRating(0.0)
                .reviewCount(0L)
                .build();
    }

    @Transactional
    public VariantDTO updateStock(AdminStockUpdateDTO dto) {
        Variant variant = variantRepository.findById(dto.getVariantId())
                .orElseThrow(() -> new ResourceNotFoundException("Varyant", dto.getVariantId()));

        variant.setStockQuantity(dto.getStockQuantity());
        Variant saved = variantRepository.save(variant);

        return VariantDTO.builder()
                .id(saved.getId())
                .size(saved.getSize())
                .stockQuantity(saved.getStockQuantity())
                .build();
    }

    public List<ProductDTO> getAllProductsForAdmin() {
        return productRepository.findAll().stream()
                .map(p -> ProductDTO.builder()
                        .id(p.getId())
                        .name(p.getName())
                        .brand(p.getBrand())
                        .categoryId(p.getCategory().getSlug())
                        .categoryName(p.getCategory().getName())
                        .basePrice(p.getBasePrice())
                        .description(p.getDescription())
                        .imageUrl(p.getImageUrl())
                        .variants(p.getVariants().stream()
                                .map(v -> VariantDTO.builder()
                                        .id(v.getId())
                                        .size(v.getSize())
                                        .stockQuantity(v.getStockQuantity())
                                        .build())
                                .collect(Collectors.toList()))
                        .build())
                .collect(Collectors.toList());
    }
}
