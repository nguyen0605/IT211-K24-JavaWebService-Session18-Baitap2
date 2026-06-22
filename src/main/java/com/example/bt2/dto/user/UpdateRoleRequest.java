package com.example.bt2.dto.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRoleRequest {
    @NotBlank(message = "Role khÃ´ng Ä‘Æ°á»£c Ä‘á»ƒ trá»‘ng")
    private String role;
}

