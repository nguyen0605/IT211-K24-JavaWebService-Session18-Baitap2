package com.example.bt2.dto.review;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateReviewRequest {
    @NotNull(message = "productId khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    private Long productId;

    @NotNull(message = "Sá»‘ sao khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    @Min(value = 1, message = "Sá»‘ sao tá»‘i thiá»ƒu lÃ  1")
    @Max(value = 5, message = "Sá»‘ sao tá»‘i Ä‘a lÃ  5")
    private Integer rating;

    @NotBlank(message = "Ná»™i dung Ä‘Ã¡nh giÃ¡ khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    private String comment;
}

