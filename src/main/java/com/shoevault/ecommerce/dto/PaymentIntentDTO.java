package com.shoevault.ecommerce.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PaymentIntentDTO {
    private String clientSecret;
    private BigDecimal amount;
    private String currency;
}
