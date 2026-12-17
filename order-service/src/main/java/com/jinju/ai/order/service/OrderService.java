package com.jinju.ai.order.service;

import com.jinju.ai.order.dto.CreateOrderRequest;
import com.jinju.ai.order.event.OrderEventPublisher;
import com.jinju.ai.order.model.Order;
import com.jinju.ai.order.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventPublisher orderEventPublisher;

    public OrderService(OrderRepository orderRepository, OrderEventPublisher orderEventPublisher) {
        this.orderRepository = orderRepository;
        this.orderEventPublisher = orderEventPublisher;
    }

    public Order create(CreateOrderRequest request) {
        Order order = new Order(request.userId(), request.product(),
                request.quantity(), request.amount());
        Order saved = orderRepository.save(order);
        orderEventPublisher.publishOrderCreated(saved);
        return saved;
    }

    public Order get(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order " + id + " not found"));
    }
}