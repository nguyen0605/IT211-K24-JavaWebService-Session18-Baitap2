package com.example.bt2.repository;

import com.example.bt2.domain.Order;
import com.example.bt2.domain.OrderStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserIdOrderByCreatedDateDesc(Long userId);

    @Query("""
        select case when count(o) > 0 then true else false end
        from Order o
        join o.items i
        where o.user.id = :userId and i.product.id = :productId and o.status = :status
        """)
    boolean hasPurchasedProduct(Long userId, Long productId, OrderStatus status);

    List<Order> findByStatus(OrderStatus status);
}

