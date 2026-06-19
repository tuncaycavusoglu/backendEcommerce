package com.shoevault.ecommerce.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReviewDTO {
    private Long id;
    private Long productId;
    private String userDisplayName;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
}
