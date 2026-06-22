package com.example.bt2.dto.product;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequest {
    @NotBlank(message = "TÃªn sáº£n pháº©m khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    private String name;

    @NotBlank(message = "MÃ´ táº£ khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    private String description;

    @NotNull(message = "GiÃ¡ khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    @DecimalMin(value = "0.0", inclusive = false, message = "GiÃ¡ pháº£i lá»›n hÆ¡n 0")
    private BigDecimal price;

    @NotBlank(message = "Size khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    private String size;

    @NotBlank(message = "Topping khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    private String toppings;
}

