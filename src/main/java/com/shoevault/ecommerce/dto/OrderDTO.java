package com.shoevault.ecommerce.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderDTO {
    private Long id;
    private BigDecimal totalPrice;
    private String status;
    private String stripePaymentId;
    private List<OrderItemDTO> items;
    private LocalDateTime createdAt;
}
