package com.shoevault.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AdminProductCreateDTO {

    @NotBlank(message = "Ürün adı zorunludur")
    private String name;

    @NotBlank(message = "Marka zorunludur")
    private String brand;

    @NotNull(message = "Kategori ID zorunludur")
    private Long categoryId;

    @NotNull(message = "Fiyat zorunludur")
    @DecimalMin(value = "0.01", message = "Fiyat 0'dan büyük olmalıdır")
    private BigDecimal basePrice;

    @NotBlank(message = "Açıklama zorunludur")
    private String description;

    private String imageUrl;

    private List<VariantCreateDTO> variants;

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class VariantCreateDTO {
        @NotNull
        private Integer size;

        @NotNull
        @Min(0)
        private Integer stockQuantity;
    }
}
