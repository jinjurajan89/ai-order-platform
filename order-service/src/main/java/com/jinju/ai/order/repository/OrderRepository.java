package com.jinju.ai.order.repository;

import com.jinju.ai.order.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}