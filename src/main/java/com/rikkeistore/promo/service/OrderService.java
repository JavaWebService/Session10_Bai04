package com.rikkeistore.promo.service;

import com.rikkeistore.promo.dto.OrderCreateRequest;
import com.rikkeistore.promo.entity.Order;
import com.rikkeistore.promo.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    @Transactional
    public Order createOrder(OrderCreateRequest request) {
        log.info("Bắt đầu tạo đơn hàng test: totalAmount={}", request.getTotalAmount());

        Order order = Order.builder()
                .totalAmount(request.getTotalAmount())
                .discountAmount(0.0)
                .finalAmount(request.getTotalAmount())
                .build();

        Order savedOrder = orderRepository.save(order);
        log.info("Tạo đơn hàng test thành công: orderId={}, totalAmount={}",
                savedOrder.getId(), savedOrder.getTotalAmount());
        return savedOrder;
    }
}
