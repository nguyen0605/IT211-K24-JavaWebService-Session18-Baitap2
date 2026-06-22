package com.example.bt2.controller;

import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/secure")
public class ProtectedController {

    @GetMapping("/ping")
    public Map<String, String> ping(Authentication authentication) {
        return Map.of(
            "message", "Báº¡n Ä‘Ã£ truy cáº­p endpoint báº£o vá»‡ thÃ nh cÃ´ng",
            "email", authentication.getName()
        );
    }
}

