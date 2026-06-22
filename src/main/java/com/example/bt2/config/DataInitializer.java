package com.example.bt2.config;

import com.example.bt2.domain.Product;
import com.example.bt2.domain.User;
import com.example.bt2.domain.UserRole;
import com.example.bt2.repository.ProductRepository;
import com.example.bt2.repository.UserRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedData(UserRepository userRepository, ProductRepository productRepository) {
        return args -> {
            if (!userRepository.existsByEmail("admin@trasua.com")) {
                userRepository.save(User.builder()
                    .phone("0900000001")
                    .email("admin@trasua.com")
                    .password(passwordEncoder.encode("123456"))
                    .role(UserRole.ROLE_ADMIN)
                    .build());
            }
            if (!userRepository.existsByEmail("staff@trasua.com")) {
                userRepository.save(User.builder()
                    .phone("0900000002")
                    .email("staff@trasua.com")
                    .password(passwordEncoder.encode("123456"))
                    .role(UserRole.ROLE_STAFF)
                    .build());
            }
            if (!userRepository.existsByEmail("customer@trasua.com")) {
                userRepository.save(User.builder()
                    .phone("0900000003")
                    .email("customer@trasua.com")
                    .password(passwordEncoder.encode("123456"))
                    .role(UserRole.ROLE_CUSTOMER)
                    .build());
            }
            if (productRepository.count() == 0) {
                productRepository.save(Product.builder()
                    .name("TrÃ  sá»¯a trÃ¢n chÃ¢u Ä‘Æ°á»ng Ä‘en")
                    .description("Vá»‹ trÃ  Ä‘áº­m, sá»¯a bÃ©o vá»«a, trÃ¢n chÃ¢u má»m.")
                    .price(new BigDecimal("45000"))
                    .size("L")
                    .toppings("TrÃ¢n chÃ¢u Ä‘en")
                    .build());
                productRepository.save(Product.builder()
                    .name("TrÃ  Ã´ long kem sá»¯a")
                    .description("Ã” long thÆ¡m nháº¹, lá»›p kem sá»¯a má»‹n.")
                    .price(new BigDecimal("49000"))
                    .size("M")
                    .toppings("Kem sá»¯a, tháº¡ch cÃ  phÃª")
                    .build());
            }
        };
    }
}

