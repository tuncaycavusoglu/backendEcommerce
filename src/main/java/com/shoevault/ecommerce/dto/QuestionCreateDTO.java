package com.shoevault.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class QuestionCreateDTO {

    @NotBlank(message = "Soru metni zorunludur")
    @Size(min = 10, max = 1000, message = "Soru 10-1000 karakter arasında olmalıdır")
    private String questionText;
}
