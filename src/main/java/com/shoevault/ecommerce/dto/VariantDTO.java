package com.shoevault.ecommerce.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VariantDTO {
    private Long id;
    private Integer size;
    private Integer stockQuantity;
}
