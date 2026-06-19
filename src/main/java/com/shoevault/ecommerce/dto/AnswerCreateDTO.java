package com.shoevault.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AnswerCreateDTO {

    @NotBlank(message = "Cevap metni zorunludur")
    @Size(min = 5, max = 2000, message = "Cevap 5-2000 karakter arasında olmalıdır")
    private String answerText;
}
