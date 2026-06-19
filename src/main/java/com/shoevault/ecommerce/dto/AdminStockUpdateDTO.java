package com.shoevault.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AdminStockUpdateDTO {

    @NotNull(message = "Varyant ID zorunludur")
    private Long variantId;

    @NotNull(message = "Stok adedi zorunludur")
    @Min(value = 0, message = "Stok adedi 0'dan küçük olamaz")
    private Integer stockQuantity;
}
