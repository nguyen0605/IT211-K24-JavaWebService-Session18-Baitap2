package com.example.bt2.service;

import com.example.bt2.domain.Order;
import com.example.bt2.domain.OrderItem;
import com.example.bt2.domain.OrderStatus;
import com.example.bt2.domain.Product;
import com.example.bt2.domain.User;
import com.example.bt2.dto.order.CreateOrderRequest;
import com.example.bt2.dto.order.OrderItemRequest;
import com.example.bt2.dto.order.OrderItemResponse;
import com.example.bt2.dto.order.OrderResponse;
import com.example.bt2.exception.BadRequestException;
import com.example.bt2.exception.ResourceNotFoundException;
import com.example.bt2.repository.OrderRepository;
import com.example.bt2.repository.ProductRepository;
import com.example.bt2.repository.UserRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Transactional
    public OrderResponse createOrder(String email, CreateOrderRequest request) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("KhÃ´ng tÃ¬m tháº¥y ngÆ°á»i dÃ¹ng"));

        Order order = Order.builder()
            .user(user)
            .createdDate(LocalDateTime.now())
            .status(OrderStatus.PENDING)
            .totalMoney(BigDecimal.ZERO)
            .items(new ArrayList<>())
            .build();

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("KhÃ´ng tÃ¬m tháº¥y sáº£n pháº©m vá»›i id = " + itemRequest.getProductId()));
            BigDecimal lineTotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            total = total.add(lineTotal);

            OrderItem orderItem = OrderItem.builder()
                .order(order)
                .product(product)
                .quantity(itemRequest.getQuantity())
                .priceBuy(product.getPrice())
                .build();
            order.getItems().add(orderItem);
        }

        order.setTotalMoney(total);
        Order savedOrder = orderRepository.save(order);
        log.info("NgÆ°á»i dÃ¹ng {} vá»«a táº¡o Ä‘Æ¡n hÃ ng mÃ£ {} vá»›i tá»•ng tiá»n {}", email, savedOrder.getId(), savedOrder.getTotalMoney());
        return toResponse(savedOrder);
    }

    public List<OrderResponse> getMyOrders(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("KhÃ´ng tÃ¬m tháº¥y ngÆ°á»i dÃ¹ng"));
        return orderRepository.findByUserIdOrderByCreatedDateDesc(user.getId()).stream()
            .map(this::toResponse)
            .toList();
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional
    public OrderResponse updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("KhÃ´ng tÃ¬m tháº¥y Ä‘Æ¡n hÃ ng vá»›i id = " + id));
        try {
            OrderStatus newStatus = OrderStatus.valueOf(status.trim().toUpperCase());
            order.setStatus(newStatus);
            Order savedOrder = orderRepository.save(order);
            log.info("ÄÆ¡n hÃ ng {} Ä‘Ã£ Ä‘Æ°á»£c cáº­p nháº­t tráº¡ng thÃ¡i thÃ nh {}", id, newStatus.name());
            return toResponse(savedOrder);
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException("Tráº¡ng thÃ¡i Ä‘Æ¡n hÃ ng khÃ´ng há»£p lá»‡");
        }
    }

    public boolean hasCompletedPurchase(Long userId, Long productId) {
        return orderRepository.hasPurchasedProduct(userId, productId, OrderStatus.COMPLETED);
    }

    public List<Order> getCompletedOrders() {
        return orderRepository.findByStatus(OrderStatus.COMPLETED);
    }

    public OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = order.getItems().stream()
            .map(item -> OrderItemResponse.builder()
                .productId(item.getProduct().getId())
                .productName(item.getProduct().getName())
                .quantity(item.getQuantity())
                .priceBuy(item.getPriceBuy())
                .build())
            .toList();

        return OrderResponse.builder()
            .id(order.getId())
            .customerEmail(order.getUser().getEmail())
            .createdDate(order.getCreatedDate())
            .status(order.getStatus().name())
            .totalMoney(order.getTotalMoney())
            .items(items)
            .build();
    }
}

