package com.shoevault.ecommerce.dto;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductDTO {
    private Long id;
    private String name;
    private String brand;
    private String categoryId;
    private String categoryName;
    private BigDecimal basePrice;
    private String description;
    private String imageUrl;
    private List<VariantDTO> variants;
    private Double averageRating;
    private Long reviewCount;
}
