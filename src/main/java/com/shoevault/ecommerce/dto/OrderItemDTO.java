package com.shoevault.ecommerce.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItemDTO {
    private Long id;
    private Long productId;
    private Long variantId;
    private String productName;
    private String productBrand;
    private String productImageUrl;
    private Integer selectedSize;
    private Integer quantity;
    private BigDecimal unitPrice;
}
