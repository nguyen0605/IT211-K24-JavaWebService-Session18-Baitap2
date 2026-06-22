package com.example.bt2.service;

import com.example.bt2.domain.Product;
import com.example.bt2.domain.Review;
import com.example.bt2.domain.User;
import com.example.bt2.dto.review.CreateReviewRequest;
import com.example.bt2.dto.review.ReviewResponse;
import com.example.bt2.exception.BadRequestException;
import com.example.bt2.repository.ReviewRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;

    public ReviewResponse createReview(String email, CreateReviewRequest request) {
        User user = userService.getUserEntityByEmail(email);
        Product product = productService.getProductEntity(request.getProductId());

        if (!orderService.hasCompletedPurchase(user.getId(), product.getId())) {
            throw new BadRequestException("Chá»‰ Ä‘Æ°á»£c Ä‘Ã¡nh giÃ¡ sáº£n pháº©m Ä‘Ã£ mua vÃ  hoÃ n thÃ nh");
        }

        Review review = reviewRepository.save(Review.builder()
            .user(user)
            .product(product)
            .rating(request.getRating())
            .comment(request.getComment())
            .createdDate(LocalDateTime.now())
            .build());

        log.info("NgÆ°á»i dÃ¹ng {} Ä‘Ã£ Ä‘Ã¡nh giÃ¡ sáº£n pháº©m {} vá»›i {} sao", email, product.getName(), request.getRating());
        return toResponse(review);
    }

    public List<ReviewResponse> getProductReviews(Long productId) {
        return reviewRepository.findByProductIdOrderByCreatedDateDesc(productId).stream()
            .map(this::toResponse)
            .toList();
    }

    private ReviewResponse toResponse(Review review) {
        return ReviewResponse.builder()
            .id(review.getId())
            .productId(review.getProduct().getId())
            .productName(review.getProduct().getName())
            .reviewerEmail(review.getUser().getEmail())
            .rating(review.getRating())
            .comment(review.getComment())
            .createdDate(review.getCreatedDate())
            .build();
    }
}

