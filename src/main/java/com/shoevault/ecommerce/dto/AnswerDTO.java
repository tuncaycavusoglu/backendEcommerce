package com.shoevault.ecommerce.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AnswerDTO {
    private Long id;
    private String adminDisplayName;
    private String answerText;
    private LocalDateTime createdAt;
}
