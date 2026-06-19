package com.shoevault.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PaymentCreateDTO {

    @NotEmpty(message = "Ödeme için en az bir ürün gereklidir")
    private List<PaymentItemDTO> items;

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class PaymentItemDTO {
        @NotNull
        private Long productId;

        @NotNull
        private Long variantId;

        @NotNull
        @Min(1)
        private Integer quantity;
    }
}
