package com.shoevault.ecommerce.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class QuestionDTO {
    private Long id;
    private Long productId;
    private String productName;
    private String userDisplayName;
    private String questionText;
    private List<AnswerDTO> answers;
    private LocalDateTime createdAt;
}
