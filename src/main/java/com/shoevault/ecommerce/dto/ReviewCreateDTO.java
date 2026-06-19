package com.shoevault.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReviewCreateDTO {

    @NotNull(message = "Puan zorunludur")
    @Min(value = 1, message = "Puan en az 1 olmalıdır")
    @Max(value = 5, message = "Puan en fazla 5 olmalıdır")
    private Integer rating;

    @NotBlank(message = "Yorum zorunludur")
    @Size(min = 5, max = 1000, message = "Yorum 5-1000 karakter arasında olmalıdır")
    private String comment;
}
