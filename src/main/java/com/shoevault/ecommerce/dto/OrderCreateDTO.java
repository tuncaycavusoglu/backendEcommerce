package com.shoevault.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderCreateDTO {

    @NotEmpty(message = "Sipariş en az bir ürün içermelidir")
    private List<OrderItemCreateDTO> items;

    @NotBlank(message = "Stripe payment ID zorunludur")
    private String stripePaymentId;

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class OrderItemCreateDTO {
        @NotNull
        private Long productId;

        @NotNull
        private Long variantId;

        @NotNull
        @Min(value = 1)
        private Integer quantity;
    }
}
